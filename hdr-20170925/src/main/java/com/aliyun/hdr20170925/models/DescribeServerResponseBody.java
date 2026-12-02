// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeServerResponseBody extends TeaModel {
    /**
     * <p>The client agent port.</p>
     * 
     * <strong>example:</strong>
     * <p>9080</p>
     */
    @NameInMap("AgentPort")
    public Integer agentPort;

    /**
     * <p>The client version.</p>
     * 
     * <strong>example:</strong>
     * <p>3.7.3</p>
     */
    @NameInMap("AgentVersion")
    public String agentVersion;

    /**
     * <p>The alias.</p>
     * 
     * <strong>example:</strong>
     * <p>bsdewmpci_rz</p>
     */
    @NameInMap("Alias")
    public String alias;

    /**
     * <p>The status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The connection status.</p>
     * 
     * <strong>example:</strong>
     * <p>connected</p>
     */
    @NameInMap("ConnectionStatus")
    public String connectionStatus;

    /**
     * <p>Indicates whether the instance is in a consistent state.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Consistent")
    public Boolean consistent;

    /**
     * <p>The number of CPU cores.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("Cpu")
    public Integer cpu;

    /**
     * <p>The recovery point policy.</p>
     */
    @NameInMap("CrashConsistentPointPolicy")
    public String crashConsistentPointPolicy;

    /**
     * <p>The disk list.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;id&quot;:&quot;0&quot;,&quot;boot&quot;:true,&quot;size&quot;:500363689984}]</p>
     */
    @NameInMap("Disks")
    public String disks;

    /**
     * <p>The error cause.</p>
     * 
     * <strong>example:</strong>
     * <p>cdr.console.plugin.failed_to_connect</p>
     */
    @NameInMap("Errno")
    public String errno;

    /**
     * <p>The completed size of full replication, in bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>3285276688384</p>
     */
    @NameInMap("FullSyncCurrentSize")
    public Long fullSyncCurrentSize;

    /**
     * <p>The progress percentage of full replication.</p>
     * 
     * <strong>example:</strong>
     * <p>17</p>
     */
    @NameInMap("FullSyncProgress")
    public Integer fullSyncProgress;

    /**
     * <p>The start time of full replication.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("FullSyncStartTime")
    public Long fullSyncStartTime;

    /**
     * <p>The total size of full replication, in bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>365072220160</p>
     */
    @NameInMap("FullSyncTotalSize")
    public Long fullSyncTotalSize;

    /**
     * <p>The hostname.</p>
     * 
     * <strong>example:</strong>
     * <p>iZ2ze0jazgwtuxettbk1ywZ</p>
     */
    @NameInMap("Hostname")
    public String hostname;

    /**
     * <p>The start time of incremental replication.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("IncrementalSyncStartTime")
    public Long incrementalSyncStartTime;

    /**
     * <p>The IP address of the protected server.</p>
     * 
     * <strong>example:</strong>
     * <p>30.42.105.6</p>
     */
    @NameInMap("IpAddress")
    public String ipAddress;

    /**
     * <p>The time when the latest recovery point was created.</p>
     * 
     * <strong>example:</strong>
     * <p>1661419052</p>
     */
    @NameInMap("LatestRecoveryPointTime")
    public String latestRecoveryPointTime;

    /**
     * <p>The memory size.</p>
     * 
     * <strong>example:</strong>
     * <p>8589934591</p>
     */
    @NameInMap("Memory")
    public Long memory;

    /**
     * <p>The returned message.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The supported operations.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;{&quot;Resynchronize&quot;:true,&quot;TestFailover&quot;:true,&quot;TestCleanup&quot;:true,&quot;ChangeRecoveryPoint&quot;:true,&quot;UnregisterServer&quot;:true,&quot;ReversedEnableReplication&quot;:true,&quot;ReversedDisableReplication&quot;:true,&quot;DisableReplication&quot;:true,&quot;CommitFailover&quot;:true,&quot;RestartServer&quot;:true,&quot;UpgradeServer&quot;:true,&quot;ForcedFailover&quot;:true,&quot;RepairReplication&quot;:true,&quot;EnableReplication&quot;:true,&quot;TriggerReversedRegister&quot;:true,&quot;SetupAgent&quot;:true,&quot;TriggerRegister&quot;:true,&quot;CollectSupportBundle&quot;:true,&quot;Failback&quot;:true}&quot;</p>
     */
    @NameInMap("Operations")
    public String operations;

    /**
     * <p>The source instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>i-bp19axn91irnsi9204xg</p>
     */
    @NameInMap("OriginalInstanceId")
    public String originalInstanceId;

    /**
     * <p>The operating system details.</p>
     * 
     * <strong>example:</strong>
     * <p>CentOS;7.9.2009</p>
     */
    @NameInMap("OsDetail")
    public String osDetail;

    /**
     * <p>The operating system type.</p>
     * 
     * <strong>example:</strong>
     * <p>linux</p>
     */
    @NameInMap("OsType")
    public String osType;

    /**
     * <p>The ID of the primary site.</p>
     * 
     * <strong>example:</strong>
     * <p>si-0001jntih0phb0i2w1ya</p>
     */
    @NameInMap("PrimarySiteId")
    public String primarySiteId;

    /**
     * <p>The ID of the failover instance.</p>
     * 
     * <strong>example:</strong>
     * <p>i-bp19axn91irnsi9204xg</p>
     */
    @NameInMap("RecoveredInstanceId")
    public String recoveredInstanceId;

    /**
     * <p>The IP address of the failover instance.</p>
     * 
     * <strong>example:</strong>
     * <p>192.168.2.2</p>
     */
    @NameInMap("RecoveredIpAddress")
    public String recoveredIpAddress;

    /**
     * <p>The number of CPU cores of the failover instance.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("RecoveryCpu")
    public Integer recoveryCpu;

    /**
     * <p>The performance level of the ESSD used by the drill or failover instance.</p>
     * 
     * <strong>example:</strong>
     * <p>PL1</p>
     */
    @NameInMap("RecoveryEssdPerformanceLevel")
    public String recoveryEssdPerformanceLevel;

    /**
     * <p>The name of the instance used for failover.</p>
     * 
     * <strong>example:</strong>
     * <p>HDR_Recovery-sr-000bzkmmlwghq3soqry2</p>
     */
    @NameInMap("RecoveryInstanceName")
    public String recoveryInstanceName;

    /**
     * <p>The instance type used for failover.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs.c5.2xlarge</p>
     */
    @NameInMap("RecoveryInstanceType")
    public String recoveryInstanceType;

    /**
     * <p>The manually configured IP address of the failover instance.</p>
     * 
     * <strong>example:</strong>
     * <p>192.168.2.2</p>
     */
    @NameInMap("RecoveryIpAddress")
    public String recoveryIpAddress;

    /**
     * <p>The memory size of the instance used for failover.</p>
     * 
     * <strong>example:</strong>
     * <p>4294967296</p>
     */
    @NameInMap("RecoveryMemory")
    public Long recoveryMemory;

    /**
     * <p>The vSwitch ID of the failover instance.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-uf61v3bg6r790ir22jqv4</p>
     */
    @NameInMap("RecoveryNetwork")
    public String recoveryNetwork;

    /**
     * <p>The content of the script executed after the failover instance is started.</p>
     * 
     * <strong>example:</strong>
     * <p>echo &quot;127.0.0.1 kubernetes.docker.internal&quot; &gt;&gt; /etc/hosts</p>
     */
    @NameInMap("RecoveryPostScriptContent")
    public String recoveryPostScriptContent;

    /**
     * <p>The type of the script executed after the drill instance is started. Valid value: SHELL.</p>
     * 
     * <strong>example:</strong>
     * <p>SHELL</p>
     */
    @NameInMap("RecoveryPostScriptType")
    public String recoveryPostScriptType;

    /**
     * <p>Specifies whether the drill instance retains the IP address of the source server. The vSwitch where the drill is performed must contain the corresponding CIDR block.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RecoveryReserveIp")
    public Boolean recoveryReserveIp;

    /**
     * <p>Specifies whether DHCP is used to automatically assign an IP address during recovery.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RecoveryUseDhcp")
    public Boolean recoveryUseDhcp;

    /**
     * <p>Specifies whether ESSDs are used as the cloud disk type for the failover instance.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RecoveryUseEssd")
    public Boolean recoveryUseEssd;

    /**
     * <p>Specifies whether standard SSDs are used as the cloud disk type for the failover instance.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RecoveryUseSsd")
    public Boolean recoveryUseSsd;

    /**
     * <p>The infrastructure ID of the destination site.</p>
     * 
     * <strong>example:</strong>
     * <p>is-000bzkmmlwgibbduuoff</p>
     */
    @NameInMap("ReplicationInfrastructureId")
    public String replicationInfrastructureId;

    /**
     * <p>The infrastructure type used for replication.</p>
     * 
     * <strong>example:</strong>
     * <p>aliyun</p>
     */
    @NameInMap("ReplicationInfrastructureType")
    public String replicationInfrastructureType;

    /**
     * <p>The vSwitch ID of the replication network.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1g0s2u3b2kbn46kiy53</p>
     */
    @NameInMap("ReplicationNetwork")
    public String replicationNetwork;

    /**
     * <p>Specifies whether DHCP is used for replication.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ReplicationUseDhcp")
    public Boolean replicationUseDhcp;

    /**
     * <p>Specifies whether ESSDs are used for the shadow instance.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ReplicationUseEssd")
    public Boolean replicationUseEssd;

    /**
     * <p>Specifies whether the source server is used for reverse replication.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ReplicationUseOriginalInstance")
    public Boolean replicationUseOriginalInstance;

    /**
     * <p>Specifies whether standard SSDs are used for the shadow instance.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ReplicationUseSsd")
    public Boolean replicationUseSsd;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>BBCC4082-98DF-5804-96C6-0E74C37C5867</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The recovery point objective, in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>45</p>
     */
    @NameInMap("Rpo")
    public Integer rpo;

    /**
     * <p>The ID of the secondary site.</p>
     * 
     * <strong>example:</strong>
     * <p>si-000imvpcegvbh6i5kd2u</p>
     */
    @NameInMap("SecondarySiteId")
    public String secondarySiteId;

    /**
     * <p>The ID of the protected server.</p>
     * 
     * <strong>example:</strong>
     * <p>sr-0005qxusucbiip0g6t93</p>
     */
    @NameInMap("ServerId")
    public String serverId;

    /**
     * <p>The gateway version of the primary site.</p>
     * 
     * <strong>example:</strong>
     * <p>3.7.3</p>
     */
    @NameInMap("SourceGatewayVersion")
    public String sourceGatewayVersion;

    /**
     * <p>The instance status.</p>
     * 
     * <strong>example:</strong>
     * <p>replicating</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The gateway version of the destination.</p>
     * 
     * <strong>example:</strong>
     * <p>i-bp13zgzv13am2n2z92lb</p>
     */
    @NameInMap("TargetGatewayVersion")
    public String targetGatewayVersion;

    /**
     * <p>The task ID.</p>
     * 
     * <strong>example:</strong>
     * <p>t-0004ka624vrza82g46ne</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <p>The status of disaster recovery drills.</p>
     * 
     * <strong>example:</strong>
     * <p>testFailovered</p>
     */
    @NameInMap("TestFailoverStatus")
    public String testFailoverStatus;

    /**
     * <p>The ID of the instance used for disaster recovery drills.</p>
     * 
     * <strong>example:</strong>
     * <p>i-bp13zgzv13am2n2z92lb</p>
     */
    @NameInMap("TestRecoveredInstanceId")
    public String testRecoveredInstanceId;

    /**
     * <p>The name of the instance used for disaster recovery drills.</p>
     * 
     * <strong>example:</strong>
     * <p>HDR_Recovery-sr-000c2rz7q8tak59pt6sw</p>
     */
    @NameInMap("TestRecoveredInstanceName")
    public String testRecoveredInstanceName;

    /**
     * <p>The IP address of the instance used for disaster recovery drills.</p>
     * 
     * <strong>example:</strong>
     * <p>192.168.2.2</p>
     */
    @NameInMap("TestRecoveredIpAddress")
    public String testRecoveredIpAddress;

    public static DescribeServerResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeServerResponseBody self = new DescribeServerResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeServerResponseBody setAgentPort(Integer agentPort) {
        this.agentPort = agentPort;
        return this;
    }
    public Integer getAgentPort() {
        return this.agentPort;
    }

    public DescribeServerResponseBody setAgentVersion(String agentVersion) {
        this.agentVersion = agentVersion;
        return this;
    }
    public String getAgentVersion() {
        return this.agentVersion;
    }

    public DescribeServerResponseBody setAlias(String alias) {
        this.alias = alias;
        return this;
    }
    public String getAlias() {
        return this.alias;
    }

    public DescribeServerResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeServerResponseBody setConnectionStatus(String connectionStatus) {
        this.connectionStatus = connectionStatus;
        return this;
    }
    public String getConnectionStatus() {
        return this.connectionStatus;
    }

    public DescribeServerResponseBody setConsistent(Boolean consistent) {
        this.consistent = consistent;
        return this;
    }
    public Boolean getConsistent() {
        return this.consistent;
    }

    public DescribeServerResponseBody setCpu(Integer cpu) {
        this.cpu = cpu;
        return this;
    }
    public Integer getCpu() {
        return this.cpu;
    }

    public DescribeServerResponseBody setCrashConsistentPointPolicy(String crashConsistentPointPolicy) {
        this.crashConsistentPointPolicy = crashConsistentPointPolicy;
        return this;
    }
    public String getCrashConsistentPointPolicy() {
        return this.crashConsistentPointPolicy;
    }

    public DescribeServerResponseBody setDisks(String disks) {
        this.disks = disks;
        return this;
    }
    public String getDisks() {
        return this.disks;
    }

    public DescribeServerResponseBody setErrno(String errno) {
        this.errno = errno;
        return this;
    }
    public String getErrno() {
        return this.errno;
    }

    public DescribeServerResponseBody setFullSyncCurrentSize(Long fullSyncCurrentSize) {
        this.fullSyncCurrentSize = fullSyncCurrentSize;
        return this;
    }
    public Long getFullSyncCurrentSize() {
        return this.fullSyncCurrentSize;
    }

    public DescribeServerResponseBody setFullSyncProgress(Integer fullSyncProgress) {
        this.fullSyncProgress = fullSyncProgress;
        return this;
    }
    public Integer getFullSyncProgress() {
        return this.fullSyncProgress;
    }

    public DescribeServerResponseBody setFullSyncStartTime(Long fullSyncStartTime) {
        this.fullSyncStartTime = fullSyncStartTime;
        return this;
    }
    public Long getFullSyncStartTime() {
        return this.fullSyncStartTime;
    }

    public DescribeServerResponseBody setFullSyncTotalSize(Long fullSyncTotalSize) {
        this.fullSyncTotalSize = fullSyncTotalSize;
        return this;
    }
    public Long getFullSyncTotalSize() {
        return this.fullSyncTotalSize;
    }

    public DescribeServerResponseBody setHostname(String hostname) {
        this.hostname = hostname;
        return this;
    }
    public String getHostname() {
        return this.hostname;
    }

    public DescribeServerResponseBody setIncrementalSyncStartTime(Long incrementalSyncStartTime) {
        this.incrementalSyncStartTime = incrementalSyncStartTime;
        return this;
    }
    public Long getIncrementalSyncStartTime() {
        return this.incrementalSyncStartTime;
    }

    public DescribeServerResponseBody setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
        return this;
    }
    public String getIpAddress() {
        return this.ipAddress;
    }

    public DescribeServerResponseBody setLatestRecoveryPointTime(String latestRecoveryPointTime) {
        this.latestRecoveryPointTime = latestRecoveryPointTime;
        return this;
    }
    public String getLatestRecoveryPointTime() {
        return this.latestRecoveryPointTime;
    }

    public DescribeServerResponseBody setMemory(Long memory) {
        this.memory = memory;
        return this;
    }
    public Long getMemory() {
        return this.memory;
    }

    public DescribeServerResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeServerResponseBody setOperations(String operations) {
        this.operations = operations;
        return this;
    }
    public String getOperations() {
        return this.operations;
    }

    public DescribeServerResponseBody setOriginalInstanceId(String originalInstanceId) {
        this.originalInstanceId = originalInstanceId;
        return this;
    }
    public String getOriginalInstanceId() {
        return this.originalInstanceId;
    }

    public DescribeServerResponseBody setOsDetail(String osDetail) {
        this.osDetail = osDetail;
        return this;
    }
    public String getOsDetail() {
        return this.osDetail;
    }

    public DescribeServerResponseBody setOsType(String osType) {
        this.osType = osType;
        return this;
    }
    public String getOsType() {
        return this.osType;
    }

    public DescribeServerResponseBody setPrimarySiteId(String primarySiteId) {
        this.primarySiteId = primarySiteId;
        return this;
    }
    public String getPrimarySiteId() {
        return this.primarySiteId;
    }

    public DescribeServerResponseBody setRecoveredInstanceId(String recoveredInstanceId) {
        this.recoveredInstanceId = recoveredInstanceId;
        return this;
    }
    public String getRecoveredInstanceId() {
        return this.recoveredInstanceId;
    }

    public DescribeServerResponseBody setRecoveredIpAddress(String recoveredIpAddress) {
        this.recoveredIpAddress = recoveredIpAddress;
        return this;
    }
    public String getRecoveredIpAddress() {
        return this.recoveredIpAddress;
    }

    public DescribeServerResponseBody setRecoveryCpu(Integer recoveryCpu) {
        this.recoveryCpu = recoveryCpu;
        return this;
    }
    public Integer getRecoveryCpu() {
        return this.recoveryCpu;
    }

    public DescribeServerResponseBody setRecoveryEssdPerformanceLevel(String recoveryEssdPerformanceLevel) {
        this.recoveryEssdPerformanceLevel = recoveryEssdPerformanceLevel;
        return this;
    }
    public String getRecoveryEssdPerformanceLevel() {
        return this.recoveryEssdPerformanceLevel;
    }

    public DescribeServerResponseBody setRecoveryInstanceName(String recoveryInstanceName) {
        this.recoveryInstanceName = recoveryInstanceName;
        return this;
    }
    public String getRecoveryInstanceName() {
        return this.recoveryInstanceName;
    }

    public DescribeServerResponseBody setRecoveryInstanceType(String recoveryInstanceType) {
        this.recoveryInstanceType = recoveryInstanceType;
        return this;
    }
    public String getRecoveryInstanceType() {
        return this.recoveryInstanceType;
    }

    public DescribeServerResponseBody setRecoveryIpAddress(String recoveryIpAddress) {
        this.recoveryIpAddress = recoveryIpAddress;
        return this;
    }
    public String getRecoveryIpAddress() {
        return this.recoveryIpAddress;
    }

    public DescribeServerResponseBody setRecoveryMemory(Long recoveryMemory) {
        this.recoveryMemory = recoveryMemory;
        return this;
    }
    public Long getRecoveryMemory() {
        return this.recoveryMemory;
    }

    public DescribeServerResponseBody setRecoveryNetwork(String recoveryNetwork) {
        this.recoveryNetwork = recoveryNetwork;
        return this;
    }
    public String getRecoveryNetwork() {
        return this.recoveryNetwork;
    }

    public DescribeServerResponseBody setRecoveryPostScriptContent(String recoveryPostScriptContent) {
        this.recoveryPostScriptContent = recoveryPostScriptContent;
        return this;
    }
    public String getRecoveryPostScriptContent() {
        return this.recoveryPostScriptContent;
    }

    public DescribeServerResponseBody setRecoveryPostScriptType(String recoveryPostScriptType) {
        this.recoveryPostScriptType = recoveryPostScriptType;
        return this;
    }
    public String getRecoveryPostScriptType() {
        return this.recoveryPostScriptType;
    }

    public DescribeServerResponseBody setRecoveryReserveIp(Boolean recoveryReserveIp) {
        this.recoveryReserveIp = recoveryReserveIp;
        return this;
    }
    public Boolean getRecoveryReserveIp() {
        return this.recoveryReserveIp;
    }

    public DescribeServerResponseBody setRecoveryUseDhcp(Boolean recoveryUseDhcp) {
        this.recoveryUseDhcp = recoveryUseDhcp;
        return this;
    }
    public Boolean getRecoveryUseDhcp() {
        return this.recoveryUseDhcp;
    }

    public DescribeServerResponseBody setRecoveryUseEssd(Boolean recoveryUseEssd) {
        this.recoveryUseEssd = recoveryUseEssd;
        return this;
    }
    public Boolean getRecoveryUseEssd() {
        return this.recoveryUseEssd;
    }

    public DescribeServerResponseBody setRecoveryUseSsd(Boolean recoveryUseSsd) {
        this.recoveryUseSsd = recoveryUseSsd;
        return this;
    }
    public Boolean getRecoveryUseSsd() {
        return this.recoveryUseSsd;
    }

    public DescribeServerResponseBody setReplicationInfrastructureId(String replicationInfrastructureId) {
        this.replicationInfrastructureId = replicationInfrastructureId;
        return this;
    }
    public String getReplicationInfrastructureId() {
        return this.replicationInfrastructureId;
    }

    public DescribeServerResponseBody setReplicationInfrastructureType(String replicationInfrastructureType) {
        this.replicationInfrastructureType = replicationInfrastructureType;
        return this;
    }
    public String getReplicationInfrastructureType() {
        return this.replicationInfrastructureType;
    }

    public DescribeServerResponseBody setReplicationNetwork(String replicationNetwork) {
        this.replicationNetwork = replicationNetwork;
        return this;
    }
    public String getReplicationNetwork() {
        return this.replicationNetwork;
    }

    public DescribeServerResponseBody setReplicationUseDhcp(Boolean replicationUseDhcp) {
        this.replicationUseDhcp = replicationUseDhcp;
        return this;
    }
    public Boolean getReplicationUseDhcp() {
        return this.replicationUseDhcp;
    }

    public DescribeServerResponseBody setReplicationUseEssd(Boolean replicationUseEssd) {
        this.replicationUseEssd = replicationUseEssd;
        return this;
    }
    public Boolean getReplicationUseEssd() {
        return this.replicationUseEssd;
    }

    public DescribeServerResponseBody setReplicationUseOriginalInstance(Boolean replicationUseOriginalInstance) {
        this.replicationUseOriginalInstance = replicationUseOriginalInstance;
        return this;
    }
    public Boolean getReplicationUseOriginalInstance() {
        return this.replicationUseOriginalInstance;
    }

    public DescribeServerResponseBody setReplicationUseSsd(Boolean replicationUseSsd) {
        this.replicationUseSsd = replicationUseSsd;
        return this;
    }
    public Boolean getReplicationUseSsd() {
        return this.replicationUseSsd;
    }

    public DescribeServerResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeServerResponseBody setRpo(Integer rpo) {
        this.rpo = rpo;
        return this;
    }
    public Integer getRpo() {
        return this.rpo;
    }

    public DescribeServerResponseBody setSecondarySiteId(String secondarySiteId) {
        this.secondarySiteId = secondarySiteId;
        return this;
    }
    public String getSecondarySiteId() {
        return this.secondarySiteId;
    }

    public DescribeServerResponseBody setServerId(String serverId) {
        this.serverId = serverId;
        return this;
    }
    public String getServerId() {
        return this.serverId;
    }

    public DescribeServerResponseBody setSourceGatewayVersion(String sourceGatewayVersion) {
        this.sourceGatewayVersion = sourceGatewayVersion;
        return this;
    }
    public String getSourceGatewayVersion() {
        return this.sourceGatewayVersion;
    }

    public DescribeServerResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DescribeServerResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DescribeServerResponseBody setTargetGatewayVersion(String targetGatewayVersion) {
        this.targetGatewayVersion = targetGatewayVersion;
        return this;
    }
    public String getTargetGatewayVersion() {
        return this.targetGatewayVersion;
    }

    public DescribeServerResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public DescribeServerResponseBody setTestFailoverStatus(String testFailoverStatus) {
        this.testFailoverStatus = testFailoverStatus;
        return this;
    }
    public String getTestFailoverStatus() {
        return this.testFailoverStatus;
    }

    public DescribeServerResponseBody setTestRecoveredInstanceId(String testRecoveredInstanceId) {
        this.testRecoveredInstanceId = testRecoveredInstanceId;
        return this;
    }
    public String getTestRecoveredInstanceId() {
        return this.testRecoveredInstanceId;
    }

    public DescribeServerResponseBody setTestRecoveredInstanceName(String testRecoveredInstanceName) {
        this.testRecoveredInstanceName = testRecoveredInstanceName;
        return this;
    }
    public String getTestRecoveredInstanceName() {
        return this.testRecoveredInstanceName;
    }

    public DescribeServerResponseBody setTestRecoveredIpAddress(String testRecoveredIpAddress) {
        this.testRecoveredIpAddress = testRecoveredIpAddress;
        return this;
    }
    public String getTestRecoveredIpAddress() {
        return this.testRecoveredIpAddress;
    }

}
