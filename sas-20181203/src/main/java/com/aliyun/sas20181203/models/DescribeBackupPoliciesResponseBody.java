// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeBackupPoliciesResponseBody extends TeaModel {
    /**
     * <p>The pagination information.</p>
     */
    @NameInMap("PageInfo")
    public DescribeBackupPoliciesResponseBodyPageInfo pageInfo;

    /**
     * <p>The details of the mitigation policy.</p>
     */
    @NameInMap("Policies")
    public java.util.List<DescribeBackupPoliciesResponseBodyPolicies> policies;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>BE120DAB-F4E7-4C53-ADC3-A97578ABF384</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeBackupPoliciesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeBackupPoliciesResponseBody self = new DescribeBackupPoliciesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeBackupPoliciesResponseBody setPageInfo(DescribeBackupPoliciesResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public DescribeBackupPoliciesResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public DescribeBackupPoliciesResponseBody setPolicies(java.util.List<DescribeBackupPoliciesResponseBodyPolicies> policies) {
        this.policies = policies;
        return this;
    }
    public java.util.List<DescribeBackupPoliciesResponseBodyPolicies> getPolicies() {
        return this.policies;
    }

    public DescribeBackupPoliciesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeBackupPoliciesResponseBodyPageInfo extends TeaModel {
        /**
         * <p>The number of data entries displayed on the current page during paged query paging.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Count")
        public Integer count;

        /**
         * <p>The page number of the returned page.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Integer currentPage;

        /**
         * <p>The number of backup policy items returned per page during paged queries. Default value: 10, which indicates that 10 backup policy items are returned on each page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of backup policies returned.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static DescribeBackupPoliciesResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            DescribeBackupPoliciesResponseBodyPageInfo self = new DescribeBackupPoliciesResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public DescribeBackupPoliciesResponseBodyPageInfo setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

        public DescribeBackupPoliciesResponseBodyPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public DescribeBackupPoliciesResponseBodyPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public DescribeBackupPoliciesResponseBodyPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

    public static class DescribeBackupPoliciesResponseBodyPolicies extends TeaModel {
        /**
         * <p>The number of errors reported by the anti-ransomware client.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("ClientErrorCount")
        public Integer clientErrorCount;

        /**
         * <p>The UUIDs of the clients in the <strong>abnormal</strong> state.</p>
         */
        @NameInMap("ClientErrorUuidList")
        public java.util.List<String> clientErrorUuidList;

        /**
         * <p>The status of the anti-ransomware client. Valid values:</p>
         * <ul>
         * <li><p><strong>running</strong>: normal</p>
         * </li>
         * <li><p><strong>exception</strong>: abnormal</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>running</p>
         */
        @NameInMap("ClientStatus")
        public String clientStatus;

        /**
         * <p>The number of clients in the normal state.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("HealthClientCount")
        public Integer healthClientCount;

        /**
         * <p>The UUIDs of the clients in the <strong>healthy</strong> state.</p>
         */
        @NameInMap("HealthClientUuidList")
        public java.util.List<String> healthClientUuidList;

        /**
         * <p>The ID of the anti-ransomware mitigation policies.</p>
         * 
         * <strong>example:</strong>
         * <p>11</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The latest update time of the status of the anti-ransomware mitigation policies. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1719488535027</p>
         */
        @NameInMap("LastStatusSyncTime")
        public Long lastStatusSyncTime;

        /**
         * <p>The name of the anti-ransomware mitigation policies.</p>
         * 
         * <strong>example:</strong>
         * <p>SecurityStrategy-20200303</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The content of the anti-ransomware protection policy. This parameter is in JSON format. The fields are described as follows:</p>
         * <ul>
         * <li><strong>IsDefault</strong>: The type of the protection policy. Valid values:<ul>
         * <li><strong>1</strong>: Recommended policy.</li>
         * <li><strong>0</strong>: Custom policy.</li>
         * </ul>
         * </li>
         * <li><strong>Include</strong>: The file types to protect. To protect all file types, set this parameter to [].</li>
         * <li><strong>Source</strong>: The server directories to protect. To protect all directories, set this parameter to [].</li>
         * <li><strong>ExcludeSystemPath</strong>: Specifies whether to exclude specified directories. Set this parameter to <strong>true</strong> to exclude the directories. If you do not want to exclude the directories, you do not need to configure this parameter.</li>
         * <li><strong>Exclude</strong>: The directories to exclude from protection. If no directories are specified for exclusion, set this parameter to [].</li>
         * <li><strong>Schedule</strong>: The execution time and interval of the data backup task. We recommend that you schedule the task during off-peak hours and avoid exact hours. Examples:<ul>
         * <li>Example 1: I|1583216092|P21D indicates that the data backup starts at 14:14:52 on March 3, 2020, and the backup interval is 3 weeks.</li>
         * <li>Example 2: I|1583216092|PT24H indicates that the data backup starts at 14:14:52 on March 3, 2020, and the backup interval is 24 hours.</li>
         * </ul>
         * </li>
         * <li><strong>Retention</strong>: The retention period of the backup data, in days. A value of 7 indicates 1 week, 365 indicates 1 year, and -1 indicates permanent retention.</li>
         * <li><strong>SpeedLimiter</strong>: The bandwidth limit for backup network traffic. For example, 0:24:30720 indicates that the bandwidth limit for backup network traffic is 30 MByte/s from 00:00 to 24:00.</li>
         * <li><strong>UseVss</strong>: Specifies whether to enable the Volume Shadow Copy Service (VSS) feature for Windows. Valid values:<ul>
         * <li><strong>true</strong>: Enabled.</li>
         * <li><strong>false</strong>: Disabled.</li>
         * </ul>
         * </li>
         * </ul>
         * <blockquote>
         * <p>The VSS feature is available only for Windows systems. Enabling this feature effectively reduces backup failures caused by file occupation by processes. We recommend that you enable this feature. After you enable this feature, file backup is not supported for disks formatted in exFAT or FAT32.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Exclude&quot;:[&quot;/bin/&quot;,&quot;/usr/bin/&quot;,&quot;/sbin/&quot;,&quot;/boot/&quot;,&quot;/proc/&quot;,&quot;/sys/&quot;,&quot;/srv/&quot;,&quot;/lib/&quot;,&quot;/selinux/&quot;,&quot;/usr/sbin/&quot;,&quot;/run/&quot;,&quot;/lib32/&quot;,&quot;/lib64/&quot;,&quot;/lost+found/&quot;,&quot;/var/lib/kubelet/&quot;,&quot;/var/lib/ntp/proc&quot;,&quot;/var/lib/container&quot;,&quot;Windows\\&quot;,&quot;Python27\\&quot;,&quot;Program Files (x86)\\&quot;,&quot;Program Files\\&quot;,&quot;Boot\\&quot;,&quot;$RECYCLE.BIN&quot;,&quot;System Volume Information\\&quot;,&quot;Users\\Administrator\\NTUSER.DAT*&quot;,&quot;ProgramData\\&quot;,&quot;pagefile.sys&quot;,&quot;Users\\Default\\NTUSER.DAT*&quot;,&quot;Users\\Administrator\\ntuser.*&quot;],&quot;ExcludeSystemPath&quot;:true,&quot;Include&quot;:[],&quot;IsDefault&quot;:1,&quot;Retention&quot;:7,&quot;Schedule&quot;:&quot;I|1630689360|PT24H&quot;,&quot;Source&quot;:[],&quot;SpeedLimiter&quot;:&quot;&quot;,&quot;UseVss&quot;:true}</p>
         */
        @NameInMap("Policy")
        public String policy;

        /**
         * <p>The region ID of the backup service selected when the anti-ransomware client is installed on a server that is not provided by Alibaba Cloud.</p>
         * 
         * <strong>example:</strong>
         * <p>ch-hangzhou</p>
         */
        @NameInMap("PolicyRegionId")
        public String policyRegionId;

        /**
         * <p>The version of the mitigation policies. Valid values:</p>
         * <ul>
         * <li>1.0.0</li>
         * <li>2.0.0</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2.0.0</p>
         */
        @NameInMap("PolicyVersion")
        public String policyVersion;

        /**
         * <p>The previous status of the anti-ransomware mitigation policies. Valid values:</p>
         * <ul>
         * <li><p><strong>enabled</strong>: The mitigation policy is manually enabled.</p>
         * </li>
         * <li><p><strong>disabled</strong>: The mitigation policy is manually disabled. After the mitigation policy is disabled, running backup nodes are stopped.</p>
         * </li>
         * <li><p><strong>closed</strong>: The mitigation policy is disabled by the system because the anti-ransomware capacity is exceeded.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>disabled</p>
         */
        @NameInMap("PreStatus")
        public String preStatus;

        /**
         * <p>The UUIDs of the servers returned after the MachineRemark request parameter is used for retrieval.</p>
         */
        @NameInMap("RemarkedUuidList")
        public java.util.List<String> remarkedUuidList;

        /**
         * <p>The method used to cover assets. Valid values:</p>
         * <ul>
         * <li><strong>ALL_MACHINE</strong>: all assets</li>
         * </ul>
         * <blockquote>
         * <p>If the policy applies to <strong>all assets</strong>, the value of this parameter is <strong>ALL_MACHINE</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>ALL_MACHINE</p>
         */
        @NameInMap("SelectType")
        public String selectType;

        /**
         * <p>The server type. Valid values:</p>
         * <ul>
         * <li><strong>OUT_CLOUD</strong>: server that is not provided by Alibaba Cloud</li>
         * <li><strong>ALIYUN</strong>: Alibaba Cloud server</li>
         * <li><strong>TRIPARTITE</strong>: Simple Application Server</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OUT_CLOUD</p>
         */
        @NameInMap("ServerType")
        public String serverType;

        /**
         * <p>The number of servers on which data backup is abnormal.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("ServiceErrorCount")
        public Integer serviceErrorCount;

        /**
         * <p>The UUIDs of the servers on which data backup is abnormal.</p>
         */
        @NameInMap("ServiceErrorUuidList")
        public java.util.List<String> serviceErrorUuidList;

        /**
         * <p>The status of the anti-ransomware mitigation policies. Valid values:</p>
         * <ul>
         * <li><p><strong>enabled</strong>: The mitigation policy is manually enabled.</p>
         * </li>
         * <li><p><strong>disabled</strong>: The mitigation policy is manually disabled. After the mitigation policy is disabled, running backup nodes are stopped.</p>
         * </li>
         * <li><p><strong>closed</strong>: The mitigation policy is disabled by the system because the anti-ransomware capacity is exceeded.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>enabled</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The upgrade status of the policy. Valid values:</p>
         * <ul>
         * <li><strong>NotUpgraded</strong>: not upgraded</li>
         * <li><strong>Upgrading</strong>: upgrading</li>
         * <li><strong>UpgradeFailed</strong>: upgrade failed</li>
         * <li><strong>UpgradeSuccess</strong>: upgrade succeeded</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Upgrading</p>
         */
        @NameInMap("UpgradeStatus")
        public String upgradeStatus;

        /**
         * <p>The UUIDs of the servers protected by the anti-ransomware mitigation policies.</p>
         */
        @NameInMap("UuidList")
        public java.util.List<String> uuidList;

        public static DescribeBackupPoliciesResponseBodyPolicies build(java.util.Map<String, ?> map) throws Exception {
            DescribeBackupPoliciesResponseBodyPolicies self = new DescribeBackupPoliciesResponseBodyPolicies();
            return TeaModel.build(map, self);
        }

        public DescribeBackupPoliciesResponseBodyPolicies setClientErrorCount(Integer clientErrorCount) {
            this.clientErrorCount = clientErrorCount;
            return this;
        }
        public Integer getClientErrorCount() {
            return this.clientErrorCount;
        }

        public DescribeBackupPoliciesResponseBodyPolicies setClientErrorUuidList(java.util.List<String> clientErrorUuidList) {
            this.clientErrorUuidList = clientErrorUuidList;
            return this;
        }
        public java.util.List<String> getClientErrorUuidList() {
            return this.clientErrorUuidList;
        }

        public DescribeBackupPoliciesResponseBodyPolicies setClientStatus(String clientStatus) {
            this.clientStatus = clientStatus;
            return this;
        }
        public String getClientStatus() {
            return this.clientStatus;
        }

        public DescribeBackupPoliciesResponseBodyPolicies setHealthClientCount(Integer healthClientCount) {
            this.healthClientCount = healthClientCount;
            return this;
        }
        public Integer getHealthClientCount() {
            return this.healthClientCount;
        }

        public DescribeBackupPoliciesResponseBodyPolicies setHealthClientUuidList(java.util.List<String> healthClientUuidList) {
            this.healthClientUuidList = healthClientUuidList;
            return this;
        }
        public java.util.List<String> getHealthClientUuidList() {
            return this.healthClientUuidList;
        }

        public DescribeBackupPoliciesResponseBodyPolicies setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public DescribeBackupPoliciesResponseBodyPolicies setLastStatusSyncTime(Long lastStatusSyncTime) {
            this.lastStatusSyncTime = lastStatusSyncTime;
            return this;
        }
        public Long getLastStatusSyncTime() {
            return this.lastStatusSyncTime;
        }

        public DescribeBackupPoliciesResponseBodyPolicies setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeBackupPoliciesResponseBodyPolicies setPolicy(String policy) {
            this.policy = policy;
            return this;
        }
        public String getPolicy() {
            return this.policy;
        }

        public DescribeBackupPoliciesResponseBodyPolicies setPolicyRegionId(String policyRegionId) {
            this.policyRegionId = policyRegionId;
            return this;
        }
        public String getPolicyRegionId() {
            return this.policyRegionId;
        }

        public DescribeBackupPoliciesResponseBodyPolicies setPolicyVersion(String policyVersion) {
            this.policyVersion = policyVersion;
            return this;
        }
        public String getPolicyVersion() {
            return this.policyVersion;
        }

        public DescribeBackupPoliciesResponseBodyPolicies setPreStatus(String preStatus) {
            this.preStatus = preStatus;
            return this;
        }
        public String getPreStatus() {
            return this.preStatus;
        }

        public DescribeBackupPoliciesResponseBodyPolicies setRemarkedUuidList(java.util.List<String> remarkedUuidList) {
            this.remarkedUuidList = remarkedUuidList;
            return this;
        }
        public java.util.List<String> getRemarkedUuidList() {
            return this.remarkedUuidList;
        }

        public DescribeBackupPoliciesResponseBodyPolicies setSelectType(String selectType) {
            this.selectType = selectType;
            return this;
        }
        public String getSelectType() {
            return this.selectType;
        }

        public DescribeBackupPoliciesResponseBodyPolicies setServerType(String serverType) {
            this.serverType = serverType;
            return this;
        }
        public String getServerType() {
            return this.serverType;
        }

        public DescribeBackupPoliciesResponseBodyPolicies setServiceErrorCount(Integer serviceErrorCount) {
            this.serviceErrorCount = serviceErrorCount;
            return this;
        }
        public Integer getServiceErrorCount() {
            return this.serviceErrorCount;
        }

        public DescribeBackupPoliciesResponseBodyPolicies setServiceErrorUuidList(java.util.List<String> serviceErrorUuidList) {
            this.serviceErrorUuidList = serviceErrorUuidList;
            return this;
        }
        public java.util.List<String> getServiceErrorUuidList() {
            return this.serviceErrorUuidList;
        }

        public DescribeBackupPoliciesResponseBodyPolicies setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeBackupPoliciesResponseBodyPolicies setUpgradeStatus(String upgradeStatus) {
            this.upgradeStatus = upgradeStatus;
            return this;
        }
        public String getUpgradeStatus() {
            return this.upgradeStatus;
        }

        public DescribeBackupPoliciesResponseBodyPolicies setUuidList(java.util.List<String> uuidList) {
            this.uuidList = uuidList;
            return this;
        }
        public java.util.List<String> getUuidList() {
            return this.uuidList;
        }

    }

}
