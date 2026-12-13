// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardbx20200202.models;

import com.aliyun.tea.*;

public class DescribeDBInstancesResponseBody extends TeaModel {
    /**
     * <p>The list of instances.</p>
     */
    @NameInMap("DBInstances")
    public java.util.List<DescribeDBInstancesResponseBodyDBInstances> DBInstances;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The page size.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>C458B1E8-1683-3645-B154-6BA32080EEA</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("TotalNumber")
    public Integer totalNumber;

    public static DescribeDBInstancesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeDBInstancesResponseBody self = new DescribeDBInstancesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeDBInstancesResponseBody setDBInstances(java.util.List<DescribeDBInstancesResponseBodyDBInstances> DBInstances) {
        this.DBInstances = DBInstances;
        return this;
    }
    public java.util.List<DescribeDBInstancesResponseBodyDBInstances> getDBInstances() {
        return this.DBInstances;
    }

    public DescribeDBInstancesResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeDBInstancesResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeDBInstancesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeDBInstancesResponseBody setTotalNumber(Integer totalNumber) {
        this.totalNumber = totalNumber;
        return this;
    }
    public Integer getTotalNumber() {
        return this.totalNumber;
    }

    public static class DescribeDBInstancesResponseBodyDBInstancesNodes extends TeaModel {
        /**
         * <p>The instance specifications.</p>
         * 
         * <strong>example:</strong>
         * <p>polarx.x4.large.2e</p>
         */
        @NameInMap("ClassCode")
        public String classCode;

        /**
         * <p>The node ID.</p>
         * 
         * <strong>example:</strong>
         * <p>pxi-zd89wrzqh******</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The node name.</p>
         * 
         * <strong>example:</strong>
         * <p>pxc-bjryuycxlckxxxx-cn</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-g-aliyun</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-g</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        public static DescribeDBInstancesResponseBodyDBInstancesNodes build(java.util.Map<String, ?> map) throws Exception {
            DescribeDBInstancesResponseBodyDBInstancesNodes self = new DescribeDBInstancesResponseBodyDBInstancesNodes();
            return TeaModel.build(map, self);
        }

        public DescribeDBInstancesResponseBodyDBInstancesNodes setClassCode(String classCode) {
            this.classCode = classCode;
            return this;
        }
        public String getClassCode() {
            return this.classCode;
        }

        public DescribeDBInstancesResponseBodyDBInstancesNodes setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public DescribeDBInstancesResponseBodyDBInstancesNodes setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeDBInstancesResponseBodyDBInstancesNodes setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public DescribeDBInstancesResponseBodyDBInstancesNodes setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

    public static class DescribeDBInstancesResponseBodyDBInstancesServerlessSummary extends TeaModel {
        /**
         * <p>The Serverless configuration version number. It increments after a configuration change.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ConfigVersion")
        public Long configVersion;

        /**
         * <p>The time when the current PCU was observed, in UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-10T00:00:00Z</p>
         */
        @NameInMap("CurrentObservedAt")
        public String currentObservedAt;

        /**
         * <p>The most recently observed effective PCU for the DN.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("CurrentPcu")
        public Double currentPcu;

        /**
         * <p>The baseline PCU for the DN. Valid values: 0 to 32, in increments of 0.5.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("DnBaselinePcu")
        public Double dnBaselinePcu;

        /**
         * <p>The maximum PCU for the DN. Valid values: 0.5 to 32. The value must be greater than the baseline PCU.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("DnMaxPcu")
        public Double dnMaxPcu;

        /**
         * <p>The Serverless mode. Currently, only the sensitive mode for the Standard Edition is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>SENSITIVE</p>
         */
        @NameInMap("ServerlessMode")
        public String serverlessMode;

        /**
         * <p>The Serverless commercial type. The value for the sensitive mode is sensitive.</p>
         * 
         * <strong>example:</strong>
         * <p>sensitive</p>
         */
        @NameInMap("ServerlessType")
        public String serverlessType;

        /**
         * <p>The current status of the Serverless operation or configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>ACTIVE</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDBInstancesResponseBodyDBInstancesServerlessSummary build(java.util.Map<String, ?> map) throws Exception {
            DescribeDBInstancesResponseBodyDBInstancesServerlessSummary self = new DescribeDBInstancesResponseBodyDBInstancesServerlessSummary();
            return TeaModel.build(map, self);
        }

        public DescribeDBInstancesResponseBodyDBInstancesServerlessSummary setConfigVersion(Long configVersion) {
            this.configVersion = configVersion;
            return this;
        }
        public Long getConfigVersion() {
            return this.configVersion;
        }

        public DescribeDBInstancesResponseBodyDBInstancesServerlessSummary setCurrentObservedAt(String currentObservedAt) {
            this.currentObservedAt = currentObservedAt;
            return this;
        }
        public String getCurrentObservedAt() {
            return this.currentObservedAt;
        }

        public DescribeDBInstancesResponseBodyDBInstancesServerlessSummary setCurrentPcu(Double currentPcu) {
            this.currentPcu = currentPcu;
            return this;
        }
        public Double getCurrentPcu() {
            return this.currentPcu;
        }

        public DescribeDBInstancesResponseBodyDBInstancesServerlessSummary setDnBaselinePcu(Double dnBaselinePcu) {
            this.dnBaselinePcu = dnBaselinePcu;
            return this;
        }
        public Double getDnBaselinePcu() {
            return this.dnBaselinePcu;
        }

        public DescribeDBInstancesResponseBodyDBInstancesServerlessSummary setDnMaxPcu(Double dnMaxPcu) {
            this.dnMaxPcu = dnMaxPcu;
            return this;
        }
        public Double getDnMaxPcu() {
            return this.dnMaxPcu;
        }

        public DescribeDBInstancesResponseBodyDBInstancesServerlessSummary setServerlessMode(String serverlessMode) {
            this.serverlessMode = serverlessMode;
            return this;
        }
        public String getServerlessMode() {
            return this.serverlessMode;
        }

        public DescribeDBInstancesResponseBodyDBInstancesServerlessSummary setServerlessType(String serverlessType) {
            this.serverlessType = serverlessType;
            return this;
        }
        public String getServerlessType() {
            return this.serverlessType;
        }

        public DescribeDBInstancesResponseBodyDBInstancesServerlessSummary setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDBInstancesResponseBodyDBInstancesTagSet extends TeaModel {
        /**
         * <p>The tag key.</p>
         * 
         * <strong>example:</strong>
         * <p>key1</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value.</p>
         * 
         * <strong>example:</strong>
         * <p>value1</p>
         */
        @NameInMap("Value")
        public String value;

        public static DescribeDBInstancesResponseBodyDBInstancesTagSet build(java.util.Map<String, ?> map) throws Exception {
            DescribeDBInstancesResponseBodyDBInstancesTagSet self = new DescribeDBInstancesResponseBodyDBInstancesTagSet();
            return TeaModel.build(map, self);
        }

        public DescribeDBInstancesResponseBodyDBInstancesTagSet setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public DescribeDBInstancesResponseBodyDBInstancesTagSet setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class DescribeDBInstancesResponseBodyDBInstances extends TeaModel {
        /**
         * <p>The name of the CDC node.</p>
         * 
         * <strong>example:</strong>
         * <p>pxc-c-dmlgit****</p>
         */
        @NameInMap("CdcInstanceName")
        public String cdcInstanceName;

        /**
         * <p>The CN node specifications. Valid values:</p>
         * <ul>
         * <li><strong>polarx.x4.medium.2e</strong>: 2 cores, 8 GB.</li>
         * <li><strong>polarx.x4.large.2e</strong>: 4 cores, 16 GB.</li>
         * <li><strong>polarx.x8.large.2e</strong>: 4 cores, 32 GB.</li>
         * <li><strong>polarx.x4.xlarge.2e</strong>: 8 cores, 32 GB.</li>
         * <li><strong>polarx.x8.xlarge.2e</strong>: 8 cores, 64 GB.</li>
         * <li><strong>polarx.x4.2xlarge.2e</strong>: 16 cores, 64 GB.</li>
         * <li><strong>polarx.x8.2xlarge.2e</strong>: 16 cores, 128 GB.</li>
         * <li><strong>polarx.x4.4xlarge.2e</strong>: 32 cores, 128 GB.</li>
         * <li><strong>polarx.x8.4xlarge.2e</strong>: 32 cores, 256 GB.</li>
         * <li><strong>polarx.st.8xlarge.2e</strong>: 60 cores, 470 GB.</li>
         * <li><strong>polarx.st.12xlarge.2e</strong>: 90 cores, 720 GB.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>polarx.x4.large.2e</p>
         */
        @NameInMap("CnNodeClassCode")
        public String cnNodeClassCode;

        /**
         * <p>The number of CN nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("CnNodeCount")
        public Integer cnNodeCount;

        /**
         * <p>The name of the column store engine instance.</p>
         * 
         * <strong>example:</strong>
         * <p>pxc-columnar-demo****</p>
         */
        @NameInMap("ColumnarInstanceName")
        public String columnarInstanceName;

        /**
         * <p>The information about the column store read-only instance.</p>
         */
        @NameInMap("ColumnarReadDBInstances")
        public java.util.List<String> columnarReadDBInstances;

        /**
         * <p>The commodity code.</p>
         * 
         * <strong>example:</strong>
         * <p>drds_polarxpre_public_cn</p>
         */
        @NameInMap("CommodityCode")
        public String commodityCode;

        /**
         * <p>Indicates whether the multi-flow log service is included. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ContainBinlogX")
        public Boolean containBinlogX;

        /**
         * <p>The CPU architecture.</p>
         * 
         * <strong>example:</strong>
         * <p>x86</p>
         */
        @NameInMap("CpuType")
        public String cpuType;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-11-01T03:49:50.000+0000</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The name of the database instance.</p>
         * 
         * <strong>example:</strong>
         * <p>pxc-xxxxx</p>
         */
        @NameInMap("DBInstanceName")
        public String DBInstanceName;

        /**
         * <p>The database type.</p>
         * 
         * <strong>example:</strong>
         * <p>polarx</p>
         */
        @NameInMap("DBType")
        public String DBType;

        /**
         * <p>The database version.</p>
         * 
         * <strong>example:</strong>
         * <p>5.7</p>
         */
        @NameInMap("DBVersion")
        public String DBVersion;

        /**
         * <p>The description of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>Test</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The DN node specifications. Valid values:</p>
         * <ul>
         * <li><strong>mysql.n2.medium.25</strong>: 2 cores, 4 GB.</li>
         * <li><strong>mysql.n4.medium.25</strong>: 2 cores, 8 GB.</li>
         * <li><strong>mysql.x8.medium.25</strong>: 2 cores, 16 GB.</li>
         * <li><strong>mysql.n2.large.25</strong>: 4 cores, 8 GB.</li>
         * <li><strong>mysql.n4.large.25</strong>: 4 cores, 16 GB.</li>
         * <li><strong>mysql.x8.large.25</strong>: 4 cores, 32 GB.</li>
         * <li><strong>mysql.n2.xlarge.25</strong>: 8 cores, 16 GB.</li>
         * <li><strong>mysql.n4.xlarge.25</strong>: 8 cores, 32 GB.</li>
         * <li><strong>mysql.x8.xlarge.25</strong>: 8 cores, 64 GB.</li>
         * <li><strong>mysql.n4.2xlarge.25</strong>: 16 cores, 64 GB.</li>
         * <li><strong>mysql.x8.2xlarge.25</strong>: 16 cores, 128 GB.</li>
         * <li><strong>mysql.x4.4xlarge.25</strong>: 32 cores, 128 GB.</li>
         * <li><strong>mysql.x8.4xlarge.25</strong>: 32 cores, 256 GB.</li>
         * <li><strong>mysql.st.8xlarge.25</strong>: 60 cores, 470 GB.</li>
         * <li><strong>mysql.st.12xlarge.25</strong>: 90 cores, 720 GB.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>mysql.n4.medium.25</p>
         */
        @NameInMap("DnNodeClassCode")
        public String dnNodeClassCode;

        /**
         * <p>The number of DN nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("DnNodeCount")
        public Integer dnNodeCount;

        /**
         * <p>The database engine.</p>
         * 
         * <strong>example:</strong>
         * <p>polarx</p>
         */
        @NameInMap("Engine")
        public String engine;

        /**
         * <p>The DPI engine version.</p>
         * 
         * <strong>example:</strong>
         * <p>8.0</p>
         */
        @NameInMap("EngineVersion")
        public String engineVersion;

        /**
         * <p>The expiration time.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-12-01T16:00:00.000+0000</p>
         */
        @NameInMap("ExpireTime")
        public String expireTime;

        /**
         * <p>Indicates whether the instance has expired.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Expired")
        public Boolean expired;

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>pxc-hzr2yeov******</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>Indicates whether the instance is locked.</p>
         * 
         * <strong>example:</strong>
         * <p>Unlock</p>
         */
        @NameInMap("LockMode")
        public String lockMode;

        /**
         * <p>The reason why the instance is locked.</p>
         * 
         * <strong>example:</strong>
         * <p>Overdue payments</p>
         */
        @NameInMap("LockReason")
        public String lockReason;

        /**
         * <p>The current Milvus version.</p>
         * 
         * <strong>example:</strong>
         * <p>polarx-kernel_5.4.12-16349923_xcluster-20210926</p>
         */
        @NameInMap("MinorVersion")
        public String minorVersion;

        /**
         * <p>The network type.</p>
         * 
         * <strong>example:</strong>
         * <p>VPC</p>
         */
        @NameInMap("Network")
        public String network;

        /**
         * <p>The node specifications.</p>
         * 
         * <strong>example:</strong>
         * <p>polarx.x4.large.2e</p>
         */
        @NameInMap("NodeClass")
        public String nodeClass;

        /**
         * <p>The number of nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("NodeCount")
        public Integer nodeCount;

        /**
         * <p>The list of nodes.</p>
         */
        @NameInMap("Nodes")
        public java.util.List<DescribeDBInstancesResponseBodyDBInstancesNodes> nodes;

        /**
         * <p>The billing method of the instance. Valid values:</p>
         * <ul>
         * <li><strong>Postpaid</strong>: Pay-as-you-go.</li>
         * <li><strong>Prepaid</strong>: Subscription.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Prepaid</p>
         */
        @NameInMap("PayType")
        public String payType;

        /**
         * <p>The primary instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>pxc-hzrof9vitxxx</p>
         */
        @NameInMap("PrimaryInstanceId")
        public String primaryInstanceId;

        /**
         * <p>The primary zone.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-j</p>
         */
        @NameInMap("PrimaryZone")
        public String primaryZone;

        /**
         * <p>The list of read-only instances.</p>
         */
        @NameInMap("ReadDBInstances")
        public java.util.List<String> readDBInstances;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The resource group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-xxxxxx</p>
         */
        @NameInMap("ResourceGroupId")
        public String resourceGroupId;

        /**
         * <p>The secondary zone.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-l</p>
         */
        @NameInMap("SecondaryZone")
        public String secondaryZone;

        /**
         * <p>The instance edition. Valid values:</p>
         * <ul>
         * <li><strong>enterprise</strong>: Enterprise Edition</li>
         * <li><strong>standard</strong>: Standard Edition</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>enterprise</p>
         */
        @NameInMap("Series")
        public String series;

        /**
         * <p>The Serverless configuration and current resource summary. This field is not returned for instances with defined specifications.</p>
         */
        @NameInMap("ServerlessSummary")
        public DescribeDBInstancesResponseBodyDBInstancesServerlessSummary serverlessSummary;

        /**
         * <p>The instance status. For more information, see the following description.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The storage type.</p>
         * 
         * <strong>example:</strong>
         * <p>custom_local_ssd | cloud_auto</p>
         */
        @NameInMap("StorageType")
        public String storageType;

        /**
         * <p>The used storage capacity.</p>
         * 
         * <strong>example:</strong>
         * <p>40658534400</p>
         */
        @NameInMap("StorageUsed")
        public Long storageUsed;

        /**
         * <p>Indicates whether the current instance supports multi-stream. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SupportBinlogX")
        public Boolean supportBinlogX;

        /**
         * <p>The tag set.</p>
         */
        @NameInMap("TagSet")
        public java.util.List<DescribeDBInstancesResponseBodyDBInstancesTagSet> tagSet;

        /**
         * <p>The tertiary zone in a Three-zone deployment when the instance is active.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-k</p>
         */
        @NameInMap("TertiaryZone")
        public String tertiaryZone;

        /**
         * <p>The topology type. Valid values:</p>
         * <ul>
         * <li><strong>3azones</strong>: Three-zone deployment.</li>
         * <li><strong>1azone</strong>: Single-zone deployment.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>3azones</p>
         */
        @NameInMap("TopologyType")
        public String topologyType;

        /**
         * <p>The instance type. Valid values:</p>
         * <ul>
         * <li><strong>ReadWrite</strong>: Primary instance.</li>
         * <li><strong>ReadOnly</strong>: Read-only instance.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ReadWrite</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The ID of the virtual private cloud (VPC).</p>
         * 
         * <strong>example:</strong>
         * <p>VPCID</p>
         */
        @NameInMap("VPCId")
        public String VPCId;

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-g</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        /**
         * <p>The GDN role.</p>
         * 
         * <strong>example:</strong>
         * <p>master | standby</p>
         */
        @NameInMap("gdnRole")
        public String gdnRole;

        /**
         * <p>Indicates whether the instance belongs to a global database network (GDN).</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("isInGdn")
        public Boolean isInGdn;

        public static DescribeDBInstancesResponseBodyDBInstances build(java.util.Map<String, ?> map) throws Exception {
            DescribeDBInstancesResponseBodyDBInstances self = new DescribeDBInstancesResponseBodyDBInstances();
            return TeaModel.build(map, self);
        }

        public DescribeDBInstancesResponseBodyDBInstances setCdcInstanceName(String cdcInstanceName) {
            this.cdcInstanceName = cdcInstanceName;
            return this;
        }
        public String getCdcInstanceName() {
            return this.cdcInstanceName;
        }

        public DescribeDBInstancesResponseBodyDBInstances setCnNodeClassCode(String cnNodeClassCode) {
            this.cnNodeClassCode = cnNodeClassCode;
            return this;
        }
        public String getCnNodeClassCode() {
            return this.cnNodeClassCode;
        }

        public DescribeDBInstancesResponseBodyDBInstances setCnNodeCount(Integer cnNodeCount) {
            this.cnNodeCount = cnNodeCount;
            return this;
        }
        public Integer getCnNodeCount() {
            return this.cnNodeCount;
        }

        public DescribeDBInstancesResponseBodyDBInstances setColumnarInstanceName(String columnarInstanceName) {
            this.columnarInstanceName = columnarInstanceName;
            return this;
        }
        public String getColumnarInstanceName() {
            return this.columnarInstanceName;
        }

        public DescribeDBInstancesResponseBodyDBInstances setColumnarReadDBInstances(java.util.List<String> columnarReadDBInstances) {
            this.columnarReadDBInstances = columnarReadDBInstances;
            return this;
        }
        public java.util.List<String> getColumnarReadDBInstances() {
            return this.columnarReadDBInstances;
        }

        public DescribeDBInstancesResponseBodyDBInstances setCommodityCode(String commodityCode) {
            this.commodityCode = commodityCode;
            return this;
        }
        public String getCommodityCode() {
            return this.commodityCode;
        }

        public DescribeDBInstancesResponseBodyDBInstances setContainBinlogX(Boolean containBinlogX) {
            this.containBinlogX = containBinlogX;
            return this;
        }
        public Boolean getContainBinlogX() {
            return this.containBinlogX;
        }

        public DescribeDBInstancesResponseBodyDBInstances setCpuType(String cpuType) {
            this.cpuType = cpuType;
            return this;
        }
        public String getCpuType() {
            return this.cpuType;
        }

        public DescribeDBInstancesResponseBodyDBInstances setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public DescribeDBInstancesResponseBodyDBInstances setDBInstanceName(String DBInstanceName) {
            this.DBInstanceName = DBInstanceName;
            return this;
        }
        public String getDBInstanceName() {
            return this.DBInstanceName;
        }

        public DescribeDBInstancesResponseBodyDBInstances setDBType(String DBType) {
            this.DBType = DBType;
            return this;
        }
        public String getDBType() {
            return this.DBType;
        }

        public DescribeDBInstancesResponseBodyDBInstances setDBVersion(String DBVersion) {
            this.DBVersion = DBVersion;
            return this;
        }
        public String getDBVersion() {
            return this.DBVersion;
        }

        public DescribeDBInstancesResponseBodyDBInstances setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DescribeDBInstancesResponseBodyDBInstances setDnNodeClassCode(String dnNodeClassCode) {
            this.dnNodeClassCode = dnNodeClassCode;
            return this;
        }
        public String getDnNodeClassCode() {
            return this.dnNodeClassCode;
        }

        public DescribeDBInstancesResponseBodyDBInstances setDnNodeCount(Integer dnNodeCount) {
            this.dnNodeCount = dnNodeCount;
            return this;
        }
        public Integer getDnNodeCount() {
            return this.dnNodeCount;
        }

        public DescribeDBInstancesResponseBodyDBInstances setEngine(String engine) {
            this.engine = engine;
            return this;
        }
        public String getEngine() {
            return this.engine;
        }

        public DescribeDBInstancesResponseBodyDBInstances setEngineVersion(String engineVersion) {
            this.engineVersion = engineVersion;
            return this;
        }
        public String getEngineVersion() {
            return this.engineVersion;
        }

        public DescribeDBInstancesResponseBodyDBInstances setExpireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public String getExpireTime() {
            return this.expireTime;
        }

        public DescribeDBInstancesResponseBodyDBInstances setExpired(Boolean expired) {
            this.expired = expired;
            return this;
        }
        public Boolean getExpired() {
            return this.expired;
        }

        public DescribeDBInstancesResponseBodyDBInstances setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public DescribeDBInstancesResponseBodyDBInstances setLockMode(String lockMode) {
            this.lockMode = lockMode;
            return this;
        }
        public String getLockMode() {
            return this.lockMode;
        }

        public DescribeDBInstancesResponseBodyDBInstances setLockReason(String lockReason) {
            this.lockReason = lockReason;
            return this;
        }
        public String getLockReason() {
            return this.lockReason;
        }

        public DescribeDBInstancesResponseBodyDBInstances setMinorVersion(String minorVersion) {
            this.minorVersion = minorVersion;
            return this;
        }
        public String getMinorVersion() {
            return this.minorVersion;
        }

        public DescribeDBInstancesResponseBodyDBInstances setNetwork(String network) {
            this.network = network;
            return this;
        }
        public String getNetwork() {
            return this.network;
        }

        public DescribeDBInstancesResponseBodyDBInstances setNodeClass(String nodeClass) {
            this.nodeClass = nodeClass;
            return this;
        }
        public String getNodeClass() {
            return this.nodeClass;
        }

        public DescribeDBInstancesResponseBodyDBInstances setNodeCount(Integer nodeCount) {
            this.nodeCount = nodeCount;
            return this;
        }
        public Integer getNodeCount() {
            return this.nodeCount;
        }

        public DescribeDBInstancesResponseBodyDBInstances setNodes(java.util.List<DescribeDBInstancesResponseBodyDBInstancesNodes> nodes) {
            this.nodes = nodes;
            return this;
        }
        public java.util.List<DescribeDBInstancesResponseBodyDBInstancesNodes> getNodes() {
            return this.nodes;
        }

        public DescribeDBInstancesResponseBodyDBInstances setPayType(String payType) {
            this.payType = payType;
            return this;
        }
        public String getPayType() {
            return this.payType;
        }

        public DescribeDBInstancesResponseBodyDBInstances setPrimaryInstanceId(String primaryInstanceId) {
            this.primaryInstanceId = primaryInstanceId;
            return this;
        }
        public String getPrimaryInstanceId() {
            return this.primaryInstanceId;
        }

        public DescribeDBInstancesResponseBodyDBInstances setPrimaryZone(String primaryZone) {
            this.primaryZone = primaryZone;
            return this;
        }
        public String getPrimaryZone() {
            return this.primaryZone;
        }

        public DescribeDBInstancesResponseBodyDBInstances setReadDBInstances(java.util.List<String> readDBInstances) {
            this.readDBInstances = readDBInstances;
            return this;
        }
        public java.util.List<String> getReadDBInstances() {
            return this.readDBInstances;
        }

        public DescribeDBInstancesResponseBodyDBInstances setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public DescribeDBInstancesResponseBodyDBInstances setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public DescribeDBInstancesResponseBodyDBInstances setSecondaryZone(String secondaryZone) {
            this.secondaryZone = secondaryZone;
            return this;
        }
        public String getSecondaryZone() {
            return this.secondaryZone;
        }

        public DescribeDBInstancesResponseBodyDBInstances setSeries(String series) {
            this.series = series;
            return this;
        }
        public String getSeries() {
            return this.series;
        }

        public DescribeDBInstancesResponseBodyDBInstances setServerlessSummary(DescribeDBInstancesResponseBodyDBInstancesServerlessSummary serverlessSummary) {
            this.serverlessSummary = serverlessSummary;
            return this;
        }
        public DescribeDBInstancesResponseBodyDBInstancesServerlessSummary getServerlessSummary() {
            return this.serverlessSummary;
        }

        public DescribeDBInstancesResponseBodyDBInstances setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeDBInstancesResponseBodyDBInstances setStorageType(String storageType) {
            this.storageType = storageType;
            return this;
        }
        public String getStorageType() {
            return this.storageType;
        }

        public DescribeDBInstancesResponseBodyDBInstances setStorageUsed(Long storageUsed) {
            this.storageUsed = storageUsed;
            return this;
        }
        public Long getStorageUsed() {
            return this.storageUsed;
        }

        public DescribeDBInstancesResponseBodyDBInstances setSupportBinlogX(Boolean supportBinlogX) {
            this.supportBinlogX = supportBinlogX;
            return this;
        }
        public Boolean getSupportBinlogX() {
            return this.supportBinlogX;
        }

        public DescribeDBInstancesResponseBodyDBInstances setTagSet(java.util.List<DescribeDBInstancesResponseBodyDBInstancesTagSet> tagSet) {
            this.tagSet = tagSet;
            return this;
        }
        public java.util.List<DescribeDBInstancesResponseBodyDBInstancesTagSet> getTagSet() {
            return this.tagSet;
        }

        public DescribeDBInstancesResponseBodyDBInstances setTertiaryZone(String tertiaryZone) {
            this.tertiaryZone = tertiaryZone;
            return this;
        }
        public String getTertiaryZone() {
            return this.tertiaryZone;
        }

        public DescribeDBInstancesResponseBodyDBInstances setTopologyType(String topologyType) {
            this.topologyType = topologyType;
            return this;
        }
        public String getTopologyType() {
            return this.topologyType;
        }

        public DescribeDBInstancesResponseBodyDBInstances setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public DescribeDBInstancesResponseBodyDBInstances setVPCId(String VPCId) {
            this.VPCId = VPCId;
            return this;
        }
        public String getVPCId() {
            return this.VPCId;
        }

        public DescribeDBInstancesResponseBodyDBInstances setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

        public DescribeDBInstancesResponseBodyDBInstances setGdnRole(String gdnRole) {
            this.gdnRole = gdnRole;
            return this;
        }
        public String getGdnRole() {
            return this.gdnRole;
        }

        public DescribeDBInstancesResponseBodyDBInstances setIsInGdn(Boolean isInGdn) {
            this.isInGdn = isInGdn;
            return this;
        }
        public Boolean getIsInGdn() {
            return this.isInGdn;
        }

    }

}
