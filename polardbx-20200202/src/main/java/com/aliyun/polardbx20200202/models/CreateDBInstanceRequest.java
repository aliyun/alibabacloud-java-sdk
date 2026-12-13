// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardbx20200202.models;

import com.aliyun.tea.*;

public class CreateDBInstanceRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable auto-renewal. Default value: true. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Enables auto-renewal.</li>
     * <li><strong>false</strong>: Disables auto-renewal.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("AutoRenew")
    public Boolean autoRenew;

    /**
     * <p>The number of compute nodes.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("CNNodeCount")
    public Integer CNNodeCount;

    /**
     * <p>The client token that is used to ensure the idempotence of the request. You can specify a unique value for each request.</p>
     * 
     * <strong>example:</strong>
     * <p>xxxxxx-xxx</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The compute node class. This parameter is required when you create an Enterprise Edition instance and is not required for a Standard Edition instance.</p>
     * <p>Enterprise Edition local node specifications:</p>
     * <ul>
     * <li><strong>polarx.x4.medium.2e</strong>: 2 vCPUs, 8 GB (general-purpose)</li>
     * <li><strong>polarx.x4.large.2e</strong>: 4 vCPUs, 16 GB (general-purpose)</li>
     * <li><strong>polarx.x4.xlarge.2e</strong>: 8 vCPUs, 32 GB (general-purpose)</li>
     * <li><strong>polarx.x4.2xlarge.2e</strong>: 16 vCPUs, 64 GB (general-purpose)</li>
     * <li><strong>polarx.x8.large.2e</strong>: 4 vCPUs, 32 GB (dedicated)</li>
     * <li><strong>polarx.x2.large.2x</strong>: 8 vCPUs, 16 GB (dedicated)</li>
     * <li><strong>polarx.x4.xlarge.2x</strong>: 8 vCPUs, 32 GB (dedicated)</li>
     * <li><strong>polarx.x8.xlarge.2e</strong>: 8 vCPUs, 64 GB (dedicated)</li>
     * <li><strong>polarx.x8.2xlarge.2e</strong>: 16 vCPUs, 128 GB (dedicated)</li>
     * <li><strong>polarx.x4.4xlarge.2e</strong>: 32 vCPUs, 128 GB (dedicated)</li>
     * <li><strong>polarx.x8.4xlarge.2e</strong>: 32 vCPUs, 256 GB (dedicated)</li>
     * <li><strong>polarx.st.8xlarge.2e</strong>: 60 vCPUs, 470 GB (dedicated)</li>
     * <li><strong>polarx.st.12xlarge.2e</strong>: 90 vCPUs, 720 GB (dedicated)</li>
     * </ul>
     * <p>Enterprise Edition cloud node specifications:</p>
     * <ul>
     * <li><strong>polarx.x4.medium.c2e</strong>: 2 vCPUs, 8 GB (general-purpose)</li>
     * <li><strong>polarx.x4.large.c2e</strong>: 4 vCPUs, 16 GB (general-purpose)</li>
     * <li><strong>polarx.x4.xlarge.c2e</strong>: 8 vCPUs, 32 GB (general-purpose)</li>
     * <li><strong>polarx.x4.2xlarge.c2e</strong>: 16 vCPUs, 64 GB (general-purpose)</li>
     * <li><strong>polarx.x8.large.c2e</strong>: 4 vCPUs, 32 GB (dedicated)</li>
     * <li><strong>polarx.x2.large.c2x</strong>: 8 vCPUs, 16 GB (dedicated)</li>
     * <li><strong>polarx.x4.xlarge.c2x</strong>: 8 vCPUs, 32 GB (dedicated)</li>
     * <li><strong>polarx.x8.xlarge.c2e</strong>: 8 vCPUs, 64 GB (dedicated)</li>
     * <li><strong>polarx.x8.2xlarge.c2e</strong>: 16 vCPUs, 128 GB (dedicated)</li>
     * <li><strong>polarx.x4.4xlarge.c2e</strong>: 32 vCPUs, 128 GB (dedicated)</li>
     * <li><strong>polarx.x8.4xlarge.c2e</strong>: 32 vCPUs, 256 GB (dedicated)</li>
     * <li><strong>polarx.st.8xlarge.c2e</strong>: 60 vCPUs, 470 GB (dedicated)</li>
     * <li><strong>polarx.st.12xlarge.c2e</strong>: 90 vCPUs, 720 GB (dedicated)</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>polarx.x4.medium.2e</p>
     */
    @NameInMap("CnClass")
    public String cnClass;

    /**
     * <p>The CPU architecture type.</p>
     * 
     * <strong>example:</strong>
     * <p>x86</p>
     */
    @NameInMap("CpuType")
    public String cpuType;

    /**
     * <p>The node class for the Standard Edition. This parameter is required when you create a Standard Edition instance and is not required for an Enterprise Edition instance.</p>
     * <p>Standard Edition local disk specifications:</p>
     * <ul>
     * <li><strong>mysql.n8.small.25</strong>: 1 vCPU, 8 GB (general-purpose)</li>
     * <li><strong>mysql.n2.medium.25</strong>: 2 vCPUs, 4 GB (general-purpose)</li>
     * <li><strong>mysql.n4.medium.25</strong>: 2 vCPUs, 8 GB (general-purpose)</li>
     * <li><strong>mysql.n8.medium.25</strong>: 2 vCPUs, 16 GB (general-purpose)</li>
     * <li><strong>mysql.n2.large.25</strong>: 4 vCPUs, 8 GB (general-purpose)</li>
     * <li><strong>mysql.n4.large.25</strong>: 4 vCPUs, 16 GB (general-purpose)</li>
     * <li><strong>mysql.n8.large.25</strong>: 4 vCPUs, 32 GB (general-purpose)</li>
     * <li><strong>mysql.n2.xlarge.25</strong>: 8 vCPUs, 16 GB (general-purpose)</li>
     * <li><strong>mysql.n4.xlarge.25</strong>: 8 vCPUs, 32 GB (general-purpose)</li>
     * <li><strong>mysql.n8.xlarge.25</strong>: 8 vCPUs, 64 GB (general-purpose)</li>
     * <li><strong>mysql.n2.2xlarge.25</strong>: 16 vCPUs, 32 GB (general-purpose)</li>
     * <li><strong>mysql.n4.2xlarge.25</strong>: 16 vCPUs, 64 GB (general-purpose)</li>
     * <li><strong>mysql.n8.2xlarge.25</strong>: 16 vCPUs, 128 GB (general-purpose)</li>
     * <li><strong>mysql.x2.medium.25</strong>: 2 vCPUs, 4 GB (dedicated)</li>
     * <li><strong>mysql.x4.medium.25</strong>: 2 vCPUs, 8 GB (dedicated)</li>
     * <li><strong>mysql.x8.medium.25</strong>: 2 vCPUs, 16 GB (dedicated)</li>
     * <li><strong>mysql.x2.large.25</strong>: 4 vCPUs, 8 GB (dedicated)</li>
     * <li><strong>mysql.x4.large.25</strong>: 4 vCPUs, 16 GB (dedicated)</li>
     * <li><strong>mysql.x8.large.25</strong>: 4 vCPUs, 32 GB (dedicated)</li>
     * <li><strong>mysql.x2.xlarge.25</strong>: 8 vCPUs, 16 GB (dedicated)</li>
     * <li><strong>mysql.x4.xlarge.25</strong>: 8 vCPUs, 32 GB (dedicated)</li>
     * <li><strong>mysql.x8.xlarge.25</strong>: 8 vCPUs, 64 GB (dedicated)</li>
     * <li><strong>mysql.x2.2xlarge.25</strong>: 16 vCPUs, 32 GB (dedicated)</li>
     * <li><strong>mysql.x4.2xlarge.25</strong>: 16 vCPUs, 64 GB (dedicated)</li>
     * <li><strong>mysql.x8.2xlarge.25</strong>: 16 vCPUs, 128 GB (dedicated)</li>
     * <li><strong>mysql.x4.4xlarge.25</strong>: 32 vCPUs, 128 GB (dedicated)</li>
     * <li><strong>mysql.x8.4xlarge.25</strong>: 32 vCPUs, 256 GB (dedicated)</li>
     * <li><strong>mysql.x4.8xlarge.25</strong>: 64 vCPUs, 256 GB (dedicated)</li>
     * <li><strong>mysql.x8.8xlarge.25</strong>: 64 vCPUs, 512 GB (dedicated)</li>
     * <li><strong>mysql.st.12xlarge.25</strong>: 90 vCPUs, 720 GB (dedicated)</li>
     * </ul>
     * <p>Standard Edition cloud disk specifications:</p>
     * <ul>
     * <li><strong>polarx.mysql.n2.medium.c25</strong>: 2 vCPUs, 4 GB (general-purpose)</li>
     * <li><strong>polarx.mysql.n4.medium.c25</strong>: 2 vCPUs, 8 GB (general-purpose)</li>
     * <li><strong>polarx.mysql.n8.medium.c25</strong>: 2 vCPUs, 16 GB (general-purpose)</li>
     * <li><strong>polarx.mysql.n2.large.c25</strong>: 4 vCPUs, 8 GB (general-purpose)</li>
     * <li><strong>polarx.mysql.n4.large.c25</strong>: 4 vCPUs, 16 GB (general-purpose)</li>
     * <li><strong>polarx.mysql.n8.large.c25</strong>: 4 vCPUs, 32 GB (general-purpose)</li>
     * <li><strong>polarx.mysql.n2.xlarge.c25</strong>: 8 vCPUs, 16 GB (general-purpose)</li>
     * <li><strong>polarx.mysql.n4.xlarge.c25</strong>: 8 vCPUs, 32 GB (general-purpose)</li>
     * <li><strong>polarx.mysql.n8.xlarge.c25</strong>: 8 vCPUs, 64 GB (general-purpose)</li>
     * <li><strong>polarx.mysql.x2.medium.c25</strong>: 2 vCPUs, 4 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x4.medium.c25</strong>: 2 vCPUs, 8 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x8.medium.c25</strong>: 2 vCPUs, 16 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x2.large.c25</strong>: 4 vCPUs, 8 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x4.large.c25</strong>: 4 vCPUs, 16 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x8.large.c25</strong>: 4 vCPUs, 32 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x2.xlarge.c25</strong>: 8 vCPUs, 16 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x4.xlarge.c25</strong>: 8 vCPUs, 32 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x8.xlarge.c25</strong>: 8 vCPUs, 64 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x2.2xlarge.c25</strong>: 16 vCPUs, 32 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x4.2xlarge.c25</strong>: 16 vCPUs, 64 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x8.2xlarge.c25</strong>: 16 vCPUs, 128 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x2.4xlarge.c25</strong>: 32 vCPUs, 64 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x4.4xlarge.c25</strong>: 32 vCPUs, 128 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x8.4xlarge.c25</strong>: 32 vCPUs, 256 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x2.8xlarge.c25</strong>: 64 vCPUs, 128 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x4.8xlarge.c25</strong>: 64 vCPUs, 256 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x8.8xlarge.c25</strong>: 64 vCPUs, 512 GB (dedicated)</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>polarx.x4.2xlarge.2d</p>
     */
    @NameInMap("DBNodeClass")
    public String DBNodeClass;

    /**
     * <p>The number of nodes in the instance. Valid values:</p>
     * <ul>
     * <li>Standard Edition: 1.</li>
     * <li>Enterprise Edition: A value greater than or equal to 2.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("DBNodeCount")
    public Integer DBNodeCount;

    /**
     * <p>The number of storage nodes.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("DNNodeCount")
    public Integer DNNodeCount;

    /**
     * <p>The description of the database.</p>
     * 
     * <strong>example:</strong>
     * <p>ods_api_apidata_mobilegame_pay_api_di</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The storage node class. This parameter is required when you create an Enterprise Edition instance and is not required for a Standard Edition instance.</p>
     * <p>Enterprise Edition local node specifications:</p>
     * <ul>
     * <li><strong>mysql.n2.medium.25</strong>: 2 vCPUs, 4 GB (general-purpose)</li>
     * <li><strong>mysql.n4.medium.25</strong>: 2 vCPUs, 8 GB (general-purpose)</li>
     * <li><strong>mysql.n2.large.25</strong>: 4 vCPUs, 8 GB (general-purpose)</li>
     * <li><strong>mysql.n4.large.25</strong>: 4 vCPUs, 16 GB (general-purpose)</li>
     * <li><strong>mysql.n4.xlarge.25</strong>: 8 vCPUs, 32 GB (general-purpose)</li>
     * <li><strong>mysql.n4.2xlarge.25</strong>: 16 vCPUs, 64 GB (general-purpose)</li>
     * <li><strong>mysql.x4.large.25</strong>: 4 vCPUs, 16 GB (dedicated)</li>
     * <li><strong>mysql.x8.large.25</strong>: 4 vCPUs, 32 GB (dedicated)</li>
     * <li><strong>mysql.x2.xlarge.25</strong>: 8 vCPUs, 16 GB (dedicated)</li>
     * <li><strong>mysql.x8.xlarge.25</strong>: 8 vCPUs, 64 GB (dedicated)</li>
     * <li><strong>mysql.x8.2xlarge.25</strong>: 16 vCPUs, 128 GB (dedicated)</li>
     * <li><strong>mysql.x4.4xlarge.25</strong>: 32 vCPUs, 128 GB (dedicated)</li>
     * <li><strong>mysql.x8.4xlarge.25</strong>: 32 vCPUs, 256 GB (dedicated)</li>
     * <li><strong>mysql.st.8xlarge.25</strong>: 60 vCPUs, 470 GB (dedicated)</li>
     * <li><strong>mysql.st.12xlarge.25</strong>: 90 vCPUs, 720 GB (dedicated)</li>
     * <li><strong>mysql.x8.45xlarge.25</strong>: 180 vCPUs, 1440 GB (dedicated)</li>
     * <li><strong>mysql.x8.60xlarge.25</strong>: 240 vCPUs, 1920 GB (dedicated)</li>
     * </ul>
     * <p>Enterprise Edition cloud node specifications:</p>
     * <ul>
     * <li><strong>polarx.mysql.n2.medium.c25</strong>: 2 vCPUs, 4 GB (general-purpose)</li>
     * <li><strong>polarx.mysql.n4.medium.c25</strong>: 2 vCPUs, 8 GB (general-purpose)</li>
     * <li><strong>polarx.mysql.n2.large.c25</strong>: 4 vCPUs, 8 GB (general-purpose)</li>
     * <li><strong>polarx.mysql.n4.large.c25</strong>: 4 vCPUs, 16 GB (general-purpose)</li>
     * <li><strong>polarx.mysql.n4.xlarge.c25</strong>: 8 vCPUs, 32 GB (general-purpose)</li>
     * <li><strong>polarx.mysql.n4.2xlarge.c25</strong>: 16 vCPUs, 64 GB (general-purpose)</li>
     * <li><strong>polarx.mysql.x4.large.c25</strong>: 4 vCPUs, 16 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x8.large.c25</strong>: 4 vCPUs, 32 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x2.xlarge.c25</strong>: 8 vCPUs, 16 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x8.xlarge.c25</strong>: 8 vCPUs, 64 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x8.2xlarge.c25</strong>: 16 vCPUs, 128 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x4.4xlarge.c25</strong>: 32 vCPUs, 128 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x8.4xlarge.c25</strong>: 32 vCPUs, 256 GB (dedicated)</li>
     * <li><strong>polarx.mysql.st.8xlarge.c25</strong>: 60 vCPUs, 470 GB (dedicated)</li>
     * <li><strong>polarx.mysql.st.12xlarge.c25</strong>: 90 vCPUs, 720 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x8.45xlarge.c25</strong>: 180 vCPUs, 1440 GB (dedicated)</li>
     * <li><strong>polarx.mysql.x8.60xlarge.c25</strong>: 240 vCPUs, 1920 GB (dedicated)</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>mysql.n4.medium.25</p>
     */
    @NameInMap("DnClass")
    public String dnClass;

    /**
     * <p>The disk space size of the storage node.</p>
     * 
     * <strong>example:</strong>
     * <p>1500</p>
     */
    @NameInMap("DnStorageSpace")
    public String dnStorageSpace;

    /**
     * <p>The MySQL DPI engine version. Valid values: 5.7 and 8.0.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>5.7</p>
     */
    @NameInMap("EngineVersion")
    public String engineVersion;

    /**
     * <p>The extra parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("ExtraParams")
    public java.util.Map<String, String> extraParams;

    /**
     * <p>Specifies whether the created instance is a column store read-only instance.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IsColumnarReadDBInstance")
    public Boolean isColumnarReadDBInstance;

    /**
     * <p>Specifies whether the instance is a read-only instance. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The instance is a read-only instance.</li>
     * <li><strong>false</strong>: The instance is not a read-only instance.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IsReadDBInstance")
    public Boolean isReadDBInstance;

    /**
     * <p>The network type. Only VPC is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc</p>
     */
    @NameInMap("NetworkType")
    public String networkType;

    /**
     * <p>The minor version number. This parameter is generally not required.</p>
     * 
     * <strong>example:</strong>
     * <p>polardb-2.4.0_standard_xcluster8.4.20-20260331</p>
     */
    @NameInMap("OriginMinorVersion")
    public String originMinorVersion;

    /**
     * <p>The billing method of the instance. Valid values:</p>
     * <ul>
     * <li><strong>PREPAY</strong>: Subscription.</li>
     * <li><strong>POSTPAY</strong>: Pay-as-you-go.</li>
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
     * <p>The name of the primary instance. This parameter is required if the instance is a read-only instance.</p>
     * 
     * <strong>example:</strong>
     * <p>pxc-*********</p>
     */
    @NameInMap("PrimaryDBInstanceName")
    public String primaryDBInstanceName;

    /**
     * <p>The primary zone.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shenzhen-e</p>
     */
    @NameInMap("PrimaryZone")
    public String primaryZone;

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
     * <p>The resource group ID. This parameter can be left empty and is currently not supported.</p>
     * 
     * <strong>example:</strong>
     * <p>null</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The secondary zone.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shenzhen-a</p>
     */
    @NameInMap("SecondaryZone")
    public String secondaryZone;

    /**
     * <p>The edition of the instance. Valid values:</p>
     * <ul>
     * <li>enterprise: Enterprise Edition.</li>
     * <li>standard: Standard Edition.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>enterprise</p>
     */
    @NameInMap("Series")
    public String series;

    /**
     * <p>The Serverless configuration. This parameter is required when PayType is set to Serverless. Only the Standard Edition with agile DN Serverless is supported. The CN PCU field is not supported. The classCode uses 1 PCU as the resource unit. DnBaselinePcu is configured independently, and the initial resources are calculated by multiplying the unit resources by DnBaselinePcu. The valid range for users is 0.5 to 32 PCUs. The scale-to-zero feature is not available.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;ServerlessMode&quot;:&quot;SENSITIVE&quot;,&quot;DnBaselinePcu&quot;:2,&quot;DnMaxPcu&quot;:4,&quot;RuleTemplateVersion&quot;:&quot;standard-sensitive-v1&quot;,&quot;Rules&quot;:[{&quot;category&quot;:&quot;enlarge&quot;,&quot;rule_num&quot;:1,&quot;window&quot;:3,&quot;silence_period&quot;:10,&quot;metric_expressions&quot;:[{&quot;metric&quot;:&quot;cpu_usage&quot;,&quot;operator&quot;:&quot;&gt;&quot;,&quot;threshold&quot;:80}]}]}</p>
     */
    @NameInMap("ServerlessConfiguration")
    public CreateDBInstanceRequestServerlessConfiguration serverlessConfiguration;

    /**
     * <p>The specification category. Valid values: general, exclusive, col_general, and col_exclusive. This parameter is required when SpecificationComplete is set to true.</p>
     * 
     * <strong>example:</strong>
     * <p>general</p>
     */
    @NameInMap("SpecCategory")
    public String specCategory;

    /**
     * <p>Specifies whether to enable the complete specification selection mode. If this parameter is set to true, the backend uses the SpecCategory and all specification parameters provided by the caller, and no longer performs server-side specification inference.</p>
     */
    @NameInMap("SpecificationComplete")
    public Boolean specificationComplete;

    /**
     * <p>The storage type. Valid values:</p>
     * <ul>
     * <li>custom_local_ssd: Local disk.</li>
     * <li>cloud_auto: Cloud disk.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cloud_auto</p>
     */
    @NameInMap("StorageType")
    public String storageType;

    /**
     * <p>The tertiary active zone in a Three-zone deployment.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shenzhen-e</p>
     */
    @NameInMap("TertiaryZone")
    public String tertiaryZone;

    /**
     * <p>The topology type. Valid values:</p>
     * <ul>
     * <li><strong>3azones</strong>: Three-zone deployment (three active zones).</li>
     * <li><strong>1azone</strong>: Single-zone deployment (one active zone).</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>3azones</p>
     */
    @NameInMap("TopologyType")
    public String topologyType;

    /**
     * <p>The subscription duration when the billing method is subscription. You can specify a duration in months or years.</p>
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
     * 
     * <strong>example:</strong>
     * <p>vpc-*****</p>
     */
    @NameInMap("VPCId")
    public String VPCId;

    /**
     * <p>The vSwitch ID.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-*********</p>
     */
    @NameInMap("VSwitchId")
    public String vSwitchId;

    /**
     * <p>The zone ID of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou-a</p>
     */
    @NameInMap("ZoneId")
    public String zoneId;

    public static CreateDBInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDBInstanceRequest self = new CreateDBInstanceRequest();
        return TeaModel.build(map, self);
    }

    public CreateDBInstanceRequest setAutoRenew(Boolean autoRenew) {
        this.autoRenew = autoRenew;
        return this;
    }
    public Boolean getAutoRenew() {
        return this.autoRenew;
    }

    public CreateDBInstanceRequest setCNNodeCount(Integer CNNodeCount) {
        this.CNNodeCount = CNNodeCount;
        return this;
    }
    public Integer getCNNodeCount() {
        return this.CNNodeCount;
    }

    public CreateDBInstanceRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateDBInstanceRequest setCnClass(String cnClass) {
        this.cnClass = cnClass;
        return this;
    }
    public String getCnClass() {
        return this.cnClass;
    }

    public CreateDBInstanceRequest setCpuType(String cpuType) {
        this.cpuType = cpuType;
        return this;
    }
    public String getCpuType() {
        return this.cpuType;
    }

    public CreateDBInstanceRequest setDBNodeClass(String DBNodeClass) {
        this.DBNodeClass = DBNodeClass;
        return this;
    }
    public String getDBNodeClass() {
        return this.DBNodeClass;
    }

    public CreateDBInstanceRequest setDBNodeCount(Integer DBNodeCount) {
        this.DBNodeCount = DBNodeCount;
        return this;
    }
    public Integer getDBNodeCount() {
        return this.DBNodeCount;
    }

    public CreateDBInstanceRequest setDNNodeCount(Integer DNNodeCount) {
        this.DNNodeCount = DNNodeCount;
        return this;
    }
    public Integer getDNNodeCount() {
        return this.DNNodeCount;
    }

    public CreateDBInstanceRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateDBInstanceRequest setDnClass(String dnClass) {
        this.dnClass = dnClass;
        return this;
    }
    public String getDnClass() {
        return this.dnClass;
    }

    public CreateDBInstanceRequest setDnStorageSpace(String dnStorageSpace) {
        this.dnStorageSpace = dnStorageSpace;
        return this;
    }
    public String getDnStorageSpace() {
        return this.dnStorageSpace;
    }

    public CreateDBInstanceRequest setEngineVersion(String engineVersion) {
        this.engineVersion = engineVersion;
        return this;
    }
    public String getEngineVersion() {
        return this.engineVersion;
    }

    public CreateDBInstanceRequest setExtraParams(java.util.Map<String, String> extraParams) {
        this.extraParams = extraParams;
        return this;
    }
    public java.util.Map<String, String> getExtraParams() {
        return this.extraParams;
    }

    public CreateDBInstanceRequest setIsColumnarReadDBInstance(Boolean isColumnarReadDBInstance) {
        this.isColumnarReadDBInstance = isColumnarReadDBInstance;
        return this;
    }
    public Boolean getIsColumnarReadDBInstance() {
        return this.isColumnarReadDBInstance;
    }

    public CreateDBInstanceRequest setIsReadDBInstance(Boolean isReadDBInstance) {
        this.isReadDBInstance = isReadDBInstance;
        return this;
    }
    public Boolean getIsReadDBInstance() {
        return this.isReadDBInstance;
    }

    public CreateDBInstanceRequest setNetworkType(String networkType) {
        this.networkType = networkType;
        return this;
    }
    public String getNetworkType() {
        return this.networkType;
    }

    public CreateDBInstanceRequest setOriginMinorVersion(String originMinorVersion) {
        this.originMinorVersion = originMinorVersion;
        return this;
    }
    public String getOriginMinorVersion() {
        return this.originMinorVersion;
    }

    public CreateDBInstanceRequest setPayType(String payType) {
        this.payType = payType;
        return this;
    }
    public String getPayType() {
        return this.payType;
    }

    public CreateDBInstanceRequest setPeriod(String period) {
        this.period = period;
        return this;
    }
    public String getPeriod() {
        return this.period;
    }

    public CreateDBInstanceRequest setPrimaryDBInstanceName(String primaryDBInstanceName) {
        this.primaryDBInstanceName = primaryDBInstanceName;
        return this;
    }
    public String getPrimaryDBInstanceName() {
        return this.primaryDBInstanceName;
    }

    public CreateDBInstanceRequest setPrimaryZone(String primaryZone) {
        this.primaryZone = primaryZone;
        return this;
    }
    public String getPrimaryZone() {
        return this.primaryZone;
    }

    public CreateDBInstanceRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateDBInstanceRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public CreateDBInstanceRequest setSecondaryZone(String secondaryZone) {
        this.secondaryZone = secondaryZone;
        return this;
    }
    public String getSecondaryZone() {
        return this.secondaryZone;
    }

    public CreateDBInstanceRequest setSeries(String series) {
        this.series = series;
        return this;
    }
    public String getSeries() {
        return this.series;
    }

    public CreateDBInstanceRequest setServerlessConfiguration(CreateDBInstanceRequestServerlessConfiguration serverlessConfiguration) {
        this.serverlessConfiguration = serverlessConfiguration;
        return this;
    }
    public CreateDBInstanceRequestServerlessConfiguration getServerlessConfiguration() {
        return this.serverlessConfiguration;
    }

    public CreateDBInstanceRequest setSpecCategory(String specCategory) {
        this.specCategory = specCategory;
        return this;
    }
    public String getSpecCategory() {
        return this.specCategory;
    }

    public CreateDBInstanceRequest setSpecificationComplete(Boolean specificationComplete) {
        this.specificationComplete = specificationComplete;
        return this;
    }
    public Boolean getSpecificationComplete() {
        return this.specificationComplete;
    }

    public CreateDBInstanceRequest setStorageType(String storageType) {
        this.storageType = storageType;
        return this;
    }
    public String getStorageType() {
        return this.storageType;
    }

    public CreateDBInstanceRequest setTertiaryZone(String tertiaryZone) {
        this.tertiaryZone = tertiaryZone;
        return this;
    }
    public String getTertiaryZone() {
        return this.tertiaryZone;
    }

    public CreateDBInstanceRequest setTopologyType(String topologyType) {
        this.topologyType = topologyType;
        return this;
    }
    public String getTopologyType() {
        return this.topologyType;
    }

    public CreateDBInstanceRequest setUsedTime(Integer usedTime) {
        this.usedTime = usedTime;
        return this;
    }
    public Integer getUsedTime() {
        return this.usedTime;
    }

    public CreateDBInstanceRequest setVPCId(String VPCId) {
        this.VPCId = VPCId;
        return this;
    }
    public String getVPCId() {
        return this.VPCId;
    }

    public CreateDBInstanceRequest setVSwitchId(String vSwitchId) {
        this.vSwitchId = vSwitchId;
        return this;
    }
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    public CreateDBInstanceRequest setZoneId(String zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public String getZoneId() {
        return this.zoneId;
    }

    public static class CreateDBInstanceRequestServerlessConfigurationRulesMetricExpressions extends TeaModel {
        /**
         * <p>The name of the metric, such as cpu_usage.</p>
         * 
         * <strong>example:</strong>
         * <p>cpu_usage</p>
         */
        @NameInMap("Metric")
        public String metric;

        /**
         * <p>The comparison operator for the metric.</p>
         * 
         * <strong>example:</strong>
         * <blockquote>
         * </blockquote>
         */
        @NameInMap("Operator")
        public String operator;

        /**
         * <p>The threshold that triggers the metric. The CPU utilization is expressed as a percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("Threshold")
        public Double threshold;

        public static CreateDBInstanceRequestServerlessConfigurationRulesMetricExpressions build(java.util.Map<String, ?> map) throws Exception {
            CreateDBInstanceRequestServerlessConfigurationRulesMetricExpressions self = new CreateDBInstanceRequestServerlessConfigurationRulesMetricExpressions();
            return TeaModel.build(map, self);
        }

        public CreateDBInstanceRequestServerlessConfigurationRulesMetricExpressions setMetric(String metric) {
            this.metric = metric;
            return this;
        }
        public String getMetric() {
            return this.metric;
        }

        public CreateDBInstanceRequestServerlessConfigurationRulesMetricExpressions setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public CreateDBInstanceRequestServerlessConfigurationRulesMetricExpressions setThreshold(Double threshold) {
            this.threshold = threshold;
            return this;
        }
        public Double getThreshold() {
            return this.threshold;
        }

    }

    public static class CreateDBInstanceRequestServerlessConfigurationRules extends TeaModel {
        /**
         * <p>The category of the elastic scaling rule. Valid values:</p>
         * <ul>
         * <li>enlarge: scale-out.</li>
         * <li>shrink: scale-in.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>enlarge</p>
         */
        @NameInMap("Category")
        public String category;

        /**
         * <p>The list of metric expressions that trigger the rule.</p>
         */
        @NameInMap("MetricExpressions")
        public java.util.List<CreateDBInstanceRequestServerlessConfigurationRulesMetricExpressions> metricExpressions;

        /**
         * <p>The rule number, which must be a positive integer.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RuleNum")
        public Integer ruleNum;

        /**
         * <p>The silence period after the rule is triggered, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("SilencePeriod")
        public Integer silencePeriod;

        /**
         * <p>The size of the calculation window for the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Window")
        public Integer window;

        public static CreateDBInstanceRequestServerlessConfigurationRules build(java.util.Map<String, ?> map) throws Exception {
            CreateDBInstanceRequestServerlessConfigurationRules self = new CreateDBInstanceRequestServerlessConfigurationRules();
            return TeaModel.build(map, self);
        }

        public CreateDBInstanceRequestServerlessConfigurationRules setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public CreateDBInstanceRequestServerlessConfigurationRules setMetricExpressions(java.util.List<CreateDBInstanceRequestServerlessConfigurationRulesMetricExpressions> metricExpressions) {
            this.metricExpressions = metricExpressions;
            return this;
        }
        public java.util.List<CreateDBInstanceRequestServerlessConfigurationRulesMetricExpressions> getMetricExpressions() {
            return this.metricExpressions;
        }

        public CreateDBInstanceRequestServerlessConfigurationRules setRuleNum(Integer ruleNum) {
            this.ruleNum = ruleNum;
            return this;
        }
        public Integer getRuleNum() {
            return this.ruleNum;
        }

        public CreateDBInstanceRequestServerlessConfigurationRules setSilencePeriod(Integer silencePeriod) {
            this.silencePeriod = silencePeriod;
            return this;
        }
        public Integer getSilencePeriod() {
            return this.silencePeriod;
        }

        public CreateDBInstanceRequestServerlessConfigurationRules setWindow(Integer window) {
            this.window = window;
            return this;
        }
        public Integer getWindow() {
            return this.window;
        }

    }

    public static class CreateDBInstanceRequestServerlessConfiguration extends TeaModel {
        /**
         * <p>The baseline PCU for the data node (DN). Valid values: 0.5 to 32, in increments of 0.5. The value is strictly verified by the backend. The agile mode only supports DN elastic scaling, and scale-to-zero is not available.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("DnBaselinePcu")
        public Double dnBaselinePcu;

        /**
         * <p>The maximum PCU for the DN. Valid values: 0.5 to 32, in increments of 0.5. The value must be greater than DnBaselinePcu and is strictly verified by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("DnMaxPcu")
        public Double dnMaxPcu;

        /**
         * <p>The version of the elastic scaling rule template. This parameter must be provided together with a non-empty Rules list.</p>
         * 
         * <strong>example:</strong>
         * <p>standard-sensitive-v1</p>
         */
        @NameInMap("RuleTemplateVersion")
        public String ruleTemplateVersion;

        /**
         * <p>The list of elastic scaling rules. You must specify at least one valid rule.</p>
         */
        @NameInMap("Rules")
        public java.util.List<CreateDBInstanceRequestServerlessConfigurationRules> rules;

        /**
         * <p>The Serverless mode. Currently, only SENSITIVE for the Standard Edition agile mode is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>SENSITIVE</p>
         */
        @NameInMap("ServerlessMode")
        public String serverlessMode;

        public static CreateDBInstanceRequestServerlessConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateDBInstanceRequestServerlessConfiguration self = new CreateDBInstanceRequestServerlessConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateDBInstanceRequestServerlessConfiguration setDnBaselinePcu(Double dnBaselinePcu) {
            this.dnBaselinePcu = dnBaselinePcu;
            return this;
        }
        public Double getDnBaselinePcu() {
            return this.dnBaselinePcu;
        }

        public CreateDBInstanceRequestServerlessConfiguration setDnMaxPcu(Double dnMaxPcu) {
            this.dnMaxPcu = dnMaxPcu;
            return this;
        }
        public Double getDnMaxPcu() {
            return this.dnMaxPcu;
        }

        public CreateDBInstanceRequestServerlessConfiguration setRuleTemplateVersion(String ruleTemplateVersion) {
            this.ruleTemplateVersion = ruleTemplateVersion;
            return this;
        }
        public String getRuleTemplateVersion() {
            return this.ruleTemplateVersion;
        }

        public CreateDBInstanceRequestServerlessConfiguration setRules(java.util.List<CreateDBInstanceRequestServerlessConfigurationRules> rules) {
            this.rules = rules;
            return this;
        }
        public java.util.List<CreateDBInstanceRequestServerlessConfigurationRules> getRules() {
            return this.rules;
        }

        public CreateDBInstanceRequestServerlessConfiguration setServerlessMode(String serverlessMode) {
            this.serverlessMode = serverlessMode;
            return this;
        }
        public String getServerlessMode() {
            return this.serverlessMode;
        }

    }

}
