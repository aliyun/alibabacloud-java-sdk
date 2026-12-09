// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeProtectionEntitiesResponseBody extends TeaModel {
    /**
     * <p>The error code or status code corresponding to the event. For ALARM events, this is the HDR business error code. For other event types, this field may be empty.</p>
     * 
     * <strong>example:</strong>
     * <p>hdr.replicaGroup.ReplicaGroupInInvalidStatus</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The returned message. The value is successful if the call succeeds, or an error description if the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The current page number for paging in the paged query. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The paging Settings for the number of entries per page in the paged query. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The protection instances.</p>
     */
    @NameInMap("ProtectionEntities")
    public DescribeProtectionEntitiesResponseBodyProtectionEntities protectionEntities;

    /**
     * <p>The request ID. This ID is generated and passed through by the POP gateway for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>01A20C92-85F8-8883-9741-74FFCEA51C9B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call was successful. If the value is false, the gateway maps the response to an API error based on the Code and Message fields.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The total number of records that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>21</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static DescribeProtectionEntitiesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeProtectionEntitiesResponseBody self = new DescribeProtectionEntitiesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeProtectionEntitiesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeProtectionEntitiesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeProtectionEntitiesResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeProtectionEntitiesResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeProtectionEntitiesResponseBody setProtectionEntities(DescribeProtectionEntitiesResponseBodyProtectionEntities protectionEntities) {
        this.protectionEntities = protectionEntities;
        return this;
    }
    public DescribeProtectionEntitiesResponseBodyProtectionEntities getProtectionEntities() {
        return this.protectionEntities;
    }

    public DescribeProtectionEntitiesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeProtectionEntitiesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DescribeProtectionEntitiesResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityCdrExtendDTO extends TeaModel {
        /**
         * <p>The protection instance ID used to filter the results. If this parameter is specified and no results are found, the ProtectionInstanceNotExist error code is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>pi-0007l1j3pd3vpljjlpv3</p>
         */
        @NameInMap("ProtectionInstanceId")
        public String protectionInstanceId;

        /**
         * <p>The number of vCPUs of the ECS instance at the disaster recovery site.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("RecoveryCpu")
        public Integer recoveryCpu;

        /**
         * <p>The cloud disk category of the ECS instance at the disaster recovery site. Valid values: cloud, cloud_efficiency, cloud_ssd, cloud_pperf, cloud_sperf, cloud_essd, local_ssd_pro, local_hdd_pro, ephemeral, and ephemeral_ssd.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud_essd</p>
         */
        @NameInMap("RecoveryDiskCategory")
        public String recoveryDiskCategory;

        /**
         * <p>The elastic IP address (EIP) instance ID attached to the ECS instance at the disaster recovery site. This field is empty if no EIP is specified.</p>
         * 
         * <strong>example:</strong>
         * <p>eip-0007l1j3pd3vpljjlpv3</p>
         */
        @NameInMap("RecoveryEipAddressId")
        public String recoveryEipAddressId;

        /**
         * <p>The name of the ECS instance at the disaster recovery site.</p>
         * 
         * <strong>example:</strong>
         * <p>iZ0007l1j3pd3vpljjZ</p>
         */
        @NameInMap("RecoveryInstanceName")
        public String recoveryInstanceName;

        /**
         * <p>The instance type of the ECS instance at the disaster recovery site.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs.c6.large</p>
         */
        @NameInMap("RecoveryInstanceType")
        public String recoveryInstanceType;

        /**
         * <p>The memory size of the ECS instance at the disaster recovery site, in MB.</p>
         * 
         * <strong>example:</strong>
         * <p>2048</p>
         */
        @NameInMap("RecoveryMemory")
        public Long recoveryMemory;

        /**
         * <p>The ID of the recovery point.</p>
         * 
         * <strong>example:</strong>
         * <p>rp-0007l1j3pd3vpljjlpv3</p>
         */
        @NameInMap("RecoveryPointId")
        public String recoveryPointId;

        /**
         * <p>The time of the recovery point. The value is a UNIX timestamp in seconds (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>1680016800</p>
         */
        @NameInMap("RecoveryPointTime")
        public Long recoveryPointTime;

        /**
         * <p>The content of the script to execute after recovery. This field is empty if the script type is NONE.</p>
         * 
         * <strong>example:</strong>
         * <p>#!/bin/sh
         * echo hello</p>
         */
        @NameInMap("RecoveryPostScriptContent")
        public String recoveryPostScriptContent;

        /**
         * <p>The type of script to execute after the ECS instance at the disaster recovery site is recovered. Valid values:</p>
         * <ul>
         * <li>NONE: No script is executed.</li>
         * <li>BAT: Windows batch script.</li>
         * <li>POWERSHELL: PowerShell script.</li>
         * <li>SHELL: Shell script.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SHELL</p>
         */
        @NameInMap("RecoveryPostScriptType")
        public String recoveryPostScriptType;

        /**
         * <p>The ID of the storage set at the disaster recovery site.</p>
         * 
         * <strong>example:</strong>
         * <p>ss-0007l1j3pd3vpljjlpv3</p>
         */
        @NameInMap("RecoveryStorageSetId")
        public String recoveryStorageSetId;

        /**
         * <p>The number of partitions in the storage set at the disaster recovery site.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("RecoveryStorageSetPartitionNumber")
        public Integer recoveryStorageSetPartitionNumber;

        /**
         * <p>Specifies whether to reuse the original ECS instance at the production site for replication. Valid values:</p>
         * <ul>
         * <li>true: Reuses the original instance.</li>
         * <li>false: Creates a new disaster recovery instance.</li>
         * </ul>
         */
        @NameInMap("ReplicationUseOriginalInstance")
        public Boolean replicationUseOriginalInstance;

        public static DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityCdrExtendDTO build(java.util.Map<String, ?> map) throws Exception {
            DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityCdrExtendDTO self = new DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityCdrExtendDTO();
            return TeaModel.build(map, self);
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityCdrExtendDTO setProtectionInstanceId(String protectionInstanceId) {
            this.protectionInstanceId = protectionInstanceId;
            return this;
        }
        public String getProtectionInstanceId() {
            return this.protectionInstanceId;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityCdrExtendDTO setRecoveryCpu(Integer recoveryCpu) {
            this.recoveryCpu = recoveryCpu;
            return this;
        }
        public Integer getRecoveryCpu() {
            return this.recoveryCpu;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityCdrExtendDTO setRecoveryDiskCategory(String recoveryDiskCategory) {
            this.recoveryDiskCategory = recoveryDiskCategory;
            return this;
        }
        public String getRecoveryDiskCategory() {
            return this.recoveryDiskCategory;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityCdrExtendDTO setRecoveryEipAddressId(String recoveryEipAddressId) {
            this.recoveryEipAddressId = recoveryEipAddressId;
            return this;
        }
        public String getRecoveryEipAddressId() {
            return this.recoveryEipAddressId;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityCdrExtendDTO setRecoveryInstanceName(String recoveryInstanceName) {
            this.recoveryInstanceName = recoveryInstanceName;
            return this;
        }
        public String getRecoveryInstanceName() {
            return this.recoveryInstanceName;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityCdrExtendDTO setRecoveryInstanceType(String recoveryInstanceType) {
            this.recoveryInstanceType = recoveryInstanceType;
            return this;
        }
        public String getRecoveryInstanceType() {
            return this.recoveryInstanceType;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityCdrExtendDTO setRecoveryMemory(Long recoveryMemory) {
            this.recoveryMemory = recoveryMemory;
            return this;
        }
        public Long getRecoveryMemory() {
            return this.recoveryMemory;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityCdrExtendDTO setRecoveryPointId(String recoveryPointId) {
            this.recoveryPointId = recoveryPointId;
            return this;
        }
        public String getRecoveryPointId() {
            return this.recoveryPointId;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityCdrExtendDTO setRecoveryPointTime(Long recoveryPointTime) {
            this.recoveryPointTime = recoveryPointTime;
            return this;
        }
        public Long getRecoveryPointTime() {
            return this.recoveryPointTime;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityCdrExtendDTO setRecoveryPostScriptContent(String recoveryPostScriptContent) {
            this.recoveryPostScriptContent = recoveryPostScriptContent;
            return this;
        }
        public String getRecoveryPostScriptContent() {
            return this.recoveryPostScriptContent;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityCdrExtendDTO setRecoveryPostScriptType(String recoveryPostScriptType) {
            this.recoveryPostScriptType = recoveryPostScriptType;
            return this;
        }
        public String getRecoveryPostScriptType() {
            return this.recoveryPostScriptType;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityCdrExtendDTO setRecoveryStorageSetId(String recoveryStorageSetId) {
            this.recoveryStorageSetId = recoveryStorageSetId;
            return this;
        }
        public String getRecoveryStorageSetId() {
            return this.recoveryStorageSetId;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityCdrExtendDTO setRecoveryStorageSetPartitionNumber(Integer recoveryStorageSetPartitionNumber) {
            this.recoveryStorageSetPartitionNumber = recoveryStorageSetPartitionNumber;
            return this;
        }
        public Integer getRecoveryStorageSetPartitionNumber() {
            return this.recoveryStorageSetPartitionNumber;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityCdrExtendDTO setReplicationUseOriginalInstance(Boolean replicationUseOriginalInstance) {
            this.replicationUseOriginalInstance = replicationUseOriginalInstance;
            return this;
        }
        public Boolean getReplicationUseOriginalInstance() {
            return this.replicationUseOriginalInstance;
        }

    }

    public static class DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityEvents extends TeaModel {
        /**
         * <p>The error code or status code corresponding to the event. For ALARM events, this is the HDR business error code. For other event types, this field may be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>hdr.replicaGroup.ReplicaGroupInInvalidStatus</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>The event type. Valid values:</p>
         * <ul>
         * <li>ALARM: Alert event.</li>
         * <li>SET_IMAGE_ID: Set recovery image.</li>
         * <li>SET_INSTANCE_TYPE: Set recovery instance type.</li>
         * <li>RECEIVE_META_DATA: Receive instance metadata.</li>
         * <li>SET_USER_AKSK: Set access credentials.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ALARM</p>
         */
        @NameInMap("EventType")
        public String eventType;

        /**
         * <p>The event level. Valid values:</p>
         * <ul>
         * <li>CRITICAL: Critical.</li>
         * <li>WARNING: Warning.</li>
         * <li>INFO: Information.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CRITICAL</p>
         */
        @NameInMap("Level")
        public String level;

        /**
         * <p>The event detail parameters in JSON string format. The content varies depending on the event type.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("Param")
        public String param;

        /**
         * <p>The ID of the resource associated with the event. The target resource varies depending on the event type.</p>
         * 
         * <strong>example:</strong>
         * <p>pi-0007l1j3pd3vpljjlpv3</p>
         */
        @NameInMap("RelationId")
        public String relationId;

        public static DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityEvents build(java.util.Map<String, ?> map) throws Exception {
            DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityEvents self = new DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityEvents();
            return TeaModel.build(map, self);
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityEvents setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityEvents setEventType(String eventType) {
            this.eventType = eventType;
            return this;
        }
        public String getEventType() {
            return this.eventType;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityEvents setLevel(String level) {
            this.level = level;
            return this;
        }
        public String getLevel() {
            return this.level;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityEvents setParam(String param) {
            this.param = param;
            return this;
        }
        public String getParam() {
            return this.param;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityEvents setRelationId(String relationId) {
            this.relationId = relationId;
            return this;
        }
        public String getRelationId() {
            return this.relationId;
        }

    }

    public static class DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityFailoverStrategy extends TeaModel {
        /**
         * <p>The custom user data of the ECS instance at the disaster recovery site, which must be Base64-encoded. This field is returned only for continuous replication disaster recovery (hdr_cdp).</p>
         * 
         * <strong>example:</strong>
         * <p>ZWNobyBoZWxsbyBlY3Mh</p>
         */
        @NameInMap("UserData")
        public String userData;

        public static DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityFailoverStrategy build(java.util.Map<String, ?> map) throws Exception {
            DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityFailoverStrategy self = new DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityFailoverStrategy();
            return TeaModel.build(map, self);
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityFailoverStrategy setUserData(String userData) {
            this.userData = userData;
            return this;
        }
        public String getUserData() {
            return this.userData;
        }

    }

    public static class DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityReplicationStrategy extends TeaModel {
        /**
         * <p>The application consistency policy. This field is returned only for continuous replication disaster recovery (hdr_cdp).</p>
         * 
         * <strong>example:</strong>
         * <p>app</p>
         */
        @NameInMap("AppConsistencyPolicy")
        public String appConsistencyPolicy;

        /**
         * <p>The consistency type. This field is returned only for continuous replication disaster recovery (hdr_cdp).</p>
         * 
         * <strong>example:</strong>
         * <p>crash</p>
         */
        @NameInMap("ConsistentType")
        public String consistentType;

        /**
         * <p>The crash consistency policy. This field is returned only for continuous replication disaster recovery (hdr_cdp).</p>
         * 
         * <strong>example:</strong>
         * <p>crash</p>
         */
        @NameInMap("CrashConsistencyPolicy")
        public String crashConsistencyPolicy;

        public static DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityReplicationStrategy build(java.util.Map<String, ?> map) throws Exception {
            DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityReplicationStrategy self = new DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityReplicationStrategy();
            return TeaModel.build(map, self);
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityReplicationStrategy setAppConsistencyPolicy(String appConsistencyPolicy) {
            this.appConsistencyPolicy = appConsistencyPolicy;
            return this;
        }
        public String getAppConsistencyPolicy() {
            return this.appConsistencyPolicy;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityReplicationStrategy setConsistentType(String consistentType) {
            this.consistentType = consistentType;
            return this;
        }
        public String getConsistentType() {
            return this.consistentType;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityReplicationStrategy setCrashConsistencyPolicy(String crashConsistencyPolicy) {
            this.crashConsistencyPolicy = crashConsistencyPolicy;
            return this;
        }
        public String getCrashConsistencyPolicy() {
            return this.crashConsistencyPolicy;
        }

    }

    public static class DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity extends TeaModel {
        /**
         * <p>The actual RPO, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>900</p>
         */
        @NameInMap("ActualRpo")
        public Integer actualRpo;

        /**
         * <p>The list of operations that can be executed on the protection instance. This list is determined by the protection instance status and the drill status. The values are the enumeration names of ProtectionInstanceAction. Common values include enableReplication (start replication), disableReplication (stop replication), testFailover (drill switch), testCleanup (drill cleanup), forcedFailover (forced fault switch), commitFailover (commit fault switch), failback (fault switchback), commitFailback (commit fault switchback), changeRecoveryPoint (change recovery point), reversedEnableReplication (start reverse replication), restart (restart), and unregister (unregister). An empty array is returned if no operations can be executed.</p>
         */
        @NameInMap("AllowActions")
        public java.util.List<String> allowActions;

        /**
         * <p>The extended information for continuous replication disaster recovery (hdr_cdp). This field is empty for cloud disk asynchronous replication (hdr_ebs).</p>
         */
        @NameInMap("CdrExtendDTO")
        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityCdrExtendDTO cdrExtendDTO;

        /**
         * <p>Indicates whether release protection is enabled for the production instance. Valid values:</p>
         * <ul>
         * <li>true: Release protection is enabled. The protection instance cannot be removed from the protection group.</li>
         * <li>false: Release protection is disabled.</li>
         * </ul>
         */
        @NameInMap("DeletionProtection")
        public Boolean deletionProtection;

        /**
         * <p>The current replication direction. Valid values:</p>
         * <ul>
         * <li>FORWARD: Forward replication from the production site to the disaster recovery site.</li>
         * <li>REVERSED: Reverse replication from the disaster recovery site to the production site.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>FORWARD</p>
         */
        @NameInMap("Direction")
        public String direction;

        /**
         * <p>The number of protected cloud disks.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("DiskCount")
        public Integer diskCount;

        /**
         * <p>The total capacity of the protected cloud disks, in GB.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("DiskSize")
        public Integer diskSize;

        /**
         * <p>The billing type of the disaster recovery site.</p>
         * 
         * <strong>example:</strong>
         * <p>PostPaid</p>
         */
        @NameInMap("DrChargeType")
        public String drChargeType;

        /**
         * <p>The ECS instance ID at the disaster recovery site.</p>
         * 
         * <strong>example:</strong>
         * <p>i-0007l1j3pd3vpljjlpv3</p>
         */
        @NameInMap("DrInstanceId")
        public String drInstanceId;

        /**
         * <p>The name of the ECS instance at the disaster recovery site.</p>
         * 
         * <strong>example:</strong>
         * <p>iZ0007l1j3pd3vpljjZ</p>
         */
        @NameInMap("DrInstanceName")
        public String drInstanceName;

        /**
         * <p>The drill ECS instance ID at the disaster recovery site.</p>
         * 
         * <strong>example:</strong>
         * <p>i-0007l1j3pd3vpljjlpv3</p>
         */
        @NameInMap("DrillInstanceId")
        public String drillInstanceId;

        /**
         * <p>The name of the drill ECS instance at the disaster recovery site.</p>
         * 
         * <strong>example:</strong>
         * <p>iZ0007l1j3pd3vpljjZ</p>
         */
        @NameInMap("DrillInstanceName")
        public String drillInstanceName;

        /**
         * <p>The drill ECS instance status. Valid values:</p>
         * <ul>
         * <li>testFailovering: Drill switch in progress.</li>
         * <li>testFailovered: Drill switch completed.</li>
         * <li>testFailoverError: Drill switch failed.</li>
         * <li>testCleanuping: Drill cleanup in progress.</li>
         * <li>testCleanupError: Drill cleanup failed.
         * This field is empty if no drill has been performed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>testFailovered</p>
         */
        @NameInMap("DrillStatus")
        public String drillStatus;

        /**
         * <p><strong>[Deprecated]</strong> Use ProtectionInstanceId instead.</p>
         * 
         * <strong>example:</strong>
         * <p>pi-0007l1j3pd3vpljjlpv3</p>
         */
        @NameInMap("EntityId")
        public String entityId;

        /**
         * <p>The error code. This field is returned when the protection instance is in an abnormal state and is used to locate faults in the replication task.</p>
         * 
         * <strong>example:</strong>
         * <p>hdr.replicaGroup.ReplicaGroupInInvalidStatus</p>
         */
        @NameInMap("Errno")
        public String errno;

        /**
         * <p>The list of events for the protection instance, which records recent alerts and configuration change events for the instance. An empty array is returned if no events exist.</p>
         */
        @NameInMap("Events")
        public java.util.List<DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityEvents> events;

        /**
         * <p>The expected recovery point objective (RPO), in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>900</p>
         */
        @NameInMap("ExpectRpo")
        public Integer expectRpo;

        /**
         * <p>The recovery policy. This field is returned only for continuous replication disaster recovery (hdr_cdp) and is empty for cloud disk asynchronous replication (hdr_ebs).</p>
         */
        @NameInMap("FailoverStrategy")
        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityFailoverStrategy failoverStrategy;

        /**
         * <p>The size of replicated data, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>900000</p>
         */
        @NameInMap("FullSyncCurrentSize")
        public Long fullSyncCurrentSize;

        /**
         * <p>The progress of full replication, as an integer percentage ranging from 0 to 100. This field is returned only when the instance is in the full replication state.</p>
         * 
         * <strong>example:</strong>
         * <p>90</p>
         */
        @NameInMap("FullSyncProgress")
        public Integer fullSyncProgress;

        /**
         * <p>The start time of full replication. The value is a UNIX timestamp in seconds (UTC). This field is returned only when the instance is in the full replication state.</p>
         * 
         * <strong>example:</strong>
         * <p>1680016800</p>
         */
        @NameInMap("FullSyncStartTime")
        public Long fullSyncStartTime;

        /**
         * <p>The total size of full replication, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>10244444</p>
         */
        @NameInMap("FullSyncTotalSize")
        public Long fullSyncTotalSize;

        /**
         * <p>The protection group ID used to filter the results.</p>
         * 
         * <strong>example:</strong>
         * <p>pg-0006k0i2oc2uokiikou2</p>
         */
        @NameInMap("GroupId")
        public String groupId;

        /**
         * <p>The billing type of the production site.</p>
         * 
         * <strong>example:</strong>
         * <p>PostPaid</p>
         */
        @NameInMap("ProductChargeType")
        public String productChargeType;

        /**
         * <p>The ECS instance ID at the production site, which is the protected instance.</p>
         * 
         * <strong>example:</strong>
         * <p>i-0007l1j3pd3vpljjlpv3</p>
         */
        @NameInMap("ProductInstanceId")
        public String productInstanceId;

        /**
         * <p>The name of the ECS instance at the production site.</p>
         * 
         * <strong>example:</strong>
         * <p>iZ0007l1j3pd3vpljjZ</p>
         */
        @NameInMap("ProductInstanceName")
        public String productInstanceName;

        /**
         * <p>The protection instance ID used to filter the results. If this parameter is specified and no results are found, the ProtectionInstanceNotExist error code is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>pi-0007l1j3pd3vpljjlpv3</p>
         */
        @NameInMap("ProtectionInstanceId")
        public String protectionInstanceId;

        /**
         * <p><strong>[Deprecated]</strong> Use DrInstanceId instead.</p>
         * 
         * <strong>example:</strong>
         * <p>i-0007l1j3pd3vpljjlpv3</p>
         */
        @NameInMap("RecoveredInstanceId")
        public String recoveredInstanceId;

        /**
         * <p><strong>[Deprecated]</strong> Use DrInstanceName instead.</p>
         * 
         * <strong>example:</strong>
         * <p>iZ0007l1j3pd3vpljjZ</p>
         */
        @NameInMap("RecoveredInstanceName")
        public String recoveredInstanceName;

        /**
         * <p>The replication health status. Valid values:</p>
         * <ul>
         * <li>healthy: Normal.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>healthy</p>
         */
        @NameInMap("ReplicationHealth")
        public String replicationHealth;

        /**
         * <p>The replication instance ID at the disaster recovery site. This field is returned only for continuous replication disaster recovery (hdr_cdp).</p>
         * 
         * <strong>example:</strong>
         * <p>i-0007l1j3pd3vpljjlpv3</p>
         */
        @NameInMap("ReplicationInstanceId")
        public String replicationInstanceId;

        /**
         * <p>The name of the replication instance at the disaster recovery site. This field is returned only for continuous replication disaster recovery (hdr_cdp).</p>
         * 
         * <strong>example:</strong>
         * <p>iZ0007l1j3pd3vpljjZ</p>
         */
        @NameInMap("ReplicationInstanceName")
        public String replicationInstanceName;

        /**
         * <p>The replication policy. This field is returned only for continuous replication disaster recovery (hdr_cdp) and is empty for cloud disk asynchronous replication (hdr_ebs).</p>
         */
        @NameInMap("ReplicationStrategy")
        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityReplicationStrategy replicationStrategy;

        /**
         * <p>The ID of the site pair.</p>
         * 
         * <strong>example:</strong>
         * <p>s-0007l1j3pd3vpljjlpv3</p>
         */
        @NameInMap("SitePairId")
        public String sitePairId;

        /**
         * <p><strong>[Deprecated]</strong> Use ProductInstanceId instead.</p>
         * 
         * <strong>example:</strong>
         * <p>i-0007l1j3pd3vpljjlpv3</p>
         */
        @NameInMap("SourceInstanceId")
        public String sourceInstanceId;

        /**
         * <p><strong>[Deprecated]</strong> Use ProductInstanceName instead.</p>
         * 
         * <strong>example:</strong>
         * <p>iZ0007l1j3pd3vpljjZ</p>
         */
        @NameInMap("SourceInstanceName")
        public String sourceInstanceName;

        /**
         * <p>The time when protection was enabled. The value is a UNIX timestamp in seconds (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>1680016800</p>
         */
        @NameInMap("StartProtectTimestamp")
        public String startProtectTimestamp;

        /**
         * <p>The protection instance status. Valid values:</p>
         * <ul>
         * <li>preparing: Preparing.</li>
         * <li>agentInstalling: Installing the agent.</li>
         * <li>agentInstalled: Agent installed.</li>
         * <li>agentInstallError: Agent installation failed.</li>
         * <li>registering: Registering.</li>
         * <li>registered: Registered.</li>
         * <li>registerError: Registration failed.</li>
         * <li>initialized: Initialized.</li>
         * <li>enableReplicating: Starting replication.</li>
         * <li>enableReplicatingError: Failed to start replication.</li>
         * <li>initialFullSync: Performing full replication.</li>
         * <li>replicating: Performing incremental replication.</li>
         * <li>replicatingError: Replication fault.</li>
         * <li>disableReplicating: Stopping replication.</li>
         * <li>disableReplicatingError: Failed to stop replication.</li>
         * <li>failovering: Fault switch in progress.</li>
         * <li>failovered: Fault switch completed.</li>
         * <li>failoverError: Fault switch failed.</li>
         * <li>committing: Committing.</li>
         * <li>committed: Committed.</li>
         * <li>commitError: Commit failed.</li>
         * <li>failbackCommitting: Committing fault switchback.</li>
         * <li>failbackCommitError: Fault switchback commit failed.</li>
         * <li>reversedRegistering: Performing reverse registration.</li>
         * <li>reversedRegistered: Reverse registration completed.</li>
         * <li>reversedRegisterError: Reverse registration failed.</li>
         * <li>reversedInitialized: Reverse initialization completed.</li>
         * <li>reversedEnableReplicating: Starting reverse replication.</li>
         * <li>reversedEnableReplicatingError: Failed to start reverse replication.</li>
         * <li>reversedInitialFullSync: Performing reverse full replication.</li>
         * <li>reversedReplicating: Performing reverse incremental replication.</li>
         * <li>reversedReplicatingError: Reverse replication fault.</li>
         * <li>reversedDisableReplicating: Stopping reverse replication.</li>
         * <li>reversedDisableReplicatingError: Failed to stop reverse replication.</li>
         * <li>failbacking: Performing fault switchback.</li>
         * <li>failbacked: Fault switchback completed.</li>
         * <li>failbackError: Fault switchback failed.</li>
         * <li>unregistering: Unregistering.</li>
         * <li>unregisterError: Unregistration failed.</li>
         * <li>repairReplicating: Repairing replication.</li>
         * <li>repairReplicatingError: Replication repair failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>replicating</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The recovery instance ID at the disaster recovery site. This field is returned only for continuous replication disaster recovery (hdr_cdp) and is empty for cloud disk asynchronous replication (hdr_ebs).</p>
         * 
         * <strong>example:</strong>
         * <p>i-0007l1j3pd3vpljjlpv3</p>
         */
        @NameInMap("TargetInstanceId")
        public String targetInstanceId;

        /**
         * <p>The name of the recovery instance at the disaster recovery site. This field is returned only for continuous replication disaster recovery (hdr_cdp).</p>
         * 
         * <strong>example:</strong>
         * <p>iZ0007l1j3pd3vpljjZ</p>
         */
        @NameInMap("TargetInstanceName")
        public String targetInstanceName;

        /**
         * <p>The ID of the task that is currently being executed on the protection instance. This field is empty if no task is being executed.</p>
         * 
         * <strong>example:</strong>
         * <p>t-000kyewg2qg82ywwy28g</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        /**
         * <p><strong>[Deprecated]</strong> Use DrillInstanceId instead.</p>
         * 
         * <strong>example:</strong>
         * <p>i-0007l1j3pd3vpljjlpv3</p>
         */
        @NameInMap("TestRecoveredInstanceId")
        public String testRecoveredInstanceId;

        /**
         * <p><strong>[Deprecated]</strong> Use DrillInstanceName instead.</p>
         * 
         * <strong>example:</strong>
         * <p>iZ0007l1j3pd3vpljjZ</p>
         */
        @NameInMap("TestRecoveredInstanceName")
        public String testRecoveredInstanceName;

        /**
         * <p>The instance protection type. This field is not used in the current version and the returned value has no business meaning.</p>
         * 
         * <strong>example:</strong>
         * <p>type</p>
         */
        @NameInMap("Type")
        public String type;

        public static DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity build(java.util.Map<String, ?> map) throws Exception {
            DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity self = new DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity();
            return TeaModel.build(map, self);
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setActualRpo(Integer actualRpo) {
            this.actualRpo = actualRpo;
            return this;
        }
        public Integer getActualRpo() {
            return this.actualRpo;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setAllowActions(java.util.List<String> allowActions) {
            this.allowActions = allowActions;
            return this;
        }
        public java.util.List<String> getAllowActions() {
            return this.allowActions;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setCdrExtendDTO(DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityCdrExtendDTO cdrExtendDTO) {
            this.cdrExtendDTO = cdrExtendDTO;
            return this;
        }
        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityCdrExtendDTO getCdrExtendDTO() {
            return this.cdrExtendDTO;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setDeletionProtection(Boolean deletionProtection) {
            this.deletionProtection = deletionProtection;
            return this;
        }
        public Boolean getDeletionProtection() {
            return this.deletionProtection;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setDirection(String direction) {
            this.direction = direction;
            return this;
        }
        public String getDirection() {
            return this.direction;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setDiskCount(Integer diskCount) {
            this.diskCount = diskCount;
            return this;
        }
        public Integer getDiskCount() {
            return this.diskCount;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setDiskSize(Integer diskSize) {
            this.diskSize = diskSize;
            return this;
        }
        public Integer getDiskSize() {
            return this.diskSize;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setDrChargeType(String drChargeType) {
            this.drChargeType = drChargeType;
            return this;
        }
        public String getDrChargeType() {
            return this.drChargeType;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setDrInstanceId(String drInstanceId) {
            this.drInstanceId = drInstanceId;
            return this;
        }
        public String getDrInstanceId() {
            return this.drInstanceId;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setDrInstanceName(String drInstanceName) {
            this.drInstanceName = drInstanceName;
            return this;
        }
        public String getDrInstanceName() {
            return this.drInstanceName;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setDrillInstanceId(String drillInstanceId) {
            this.drillInstanceId = drillInstanceId;
            return this;
        }
        public String getDrillInstanceId() {
            return this.drillInstanceId;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setDrillInstanceName(String drillInstanceName) {
            this.drillInstanceName = drillInstanceName;
            return this;
        }
        public String getDrillInstanceName() {
            return this.drillInstanceName;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setDrillStatus(String drillStatus) {
            this.drillStatus = drillStatus;
            return this;
        }
        public String getDrillStatus() {
            return this.drillStatus;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setEntityId(String entityId) {
            this.entityId = entityId;
            return this;
        }
        public String getEntityId() {
            return this.entityId;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setErrno(String errno) {
            this.errno = errno;
            return this;
        }
        public String getErrno() {
            return this.errno;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setEvents(java.util.List<DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityEvents> events) {
            this.events = events;
            return this;
        }
        public java.util.List<DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityEvents> getEvents() {
            return this.events;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setExpectRpo(Integer expectRpo) {
            this.expectRpo = expectRpo;
            return this;
        }
        public Integer getExpectRpo() {
            return this.expectRpo;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setFailoverStrategy(DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityFailoverStrategy failoverStrategy) {
            this.failoverStrategy = failoverStrategy;
            return this;
        }
        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityFailoverStrategy getFailoverStrategy() {
            return this.failoverStrategy;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setFullSyncCurrentSize(Long fullSyncCurrentSize) {
            this.fullSyncCurrentSize = fullSyncCurrentSize;
            return this;
        }
        public Long getFullSyncCurrentSize() {
            return this.fullSyncCurrentSize;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setFullSyncProgress(Integer fullSyncProgress) {
            this.fullSyncProgress = fullSyncProgress;
            return this;
        }
        public Integer getFullSyncProgress() {
            return this.fullSyncProgress;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setFullSyncStartTime(Long fullSyncStartTime) {
            this.fullSyncStartTime = fullSyncStartTime;
            return this;
        }
        public Long getFullSyncStartTime() {
            return this.fullSyncStartTime;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setFullSyncTotalSize(Long fullSyncTotalSize) {
            this.fullSyncTotalSize = fullSyncTotalSize;
            return this;
        }
        public Long getFullSyncTotalSize() {
            return this.fullSyncTotalSize;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setGroupId(String groupId) {
            this.groupId = groupId;
            return this;
        }
        public String getGroupId() {
            return this.groupId;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setProductChargeType(String productChargeType) {
            this.productChargeType = productChargeType;
            return this;
        }
        public String getProductChargeType() {
            return this.productChargeType;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setProductInstanceId(String productInstanceId) {
            this.productInstanceId = productInstanceId;
            return this;
        }
        public String getProductInstanceId() {
            return this.productInstanceId;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setProductInstanceName(String productInstanceName) {
            this.productInstanceName = productInstanceName;
            return this;
        }
        public String getProductInstanceName() {
            return this.productInstanceName;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setProtectionInstanceId(String protectionInstanceId) {
            this.protectionInstanceId = protectionInstanceId;
            return this;
        }
        public String getProtectionInstanceId() {
            return this.protectionInstanceId;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setRecoveredInstanceId(String recoveredInstanceId) {
            this.recoveredInstanceId = recoveredInstanceId;
            return this;
        }
        public String getRecoveredInstanceId() {
            return this.recoveredInstanceId;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setRecoveredInstanceName(String recoveredInstanceName) {
            this.recoveredInstanceName = recoveredInstanceName;
            return this;
        }
        public String getRecoveredInstanceName() {
            return this.recoveredInstanceName;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setReplicationHealth(String replicationHealth) {
            this.replicationHealth = replicationHealth;
            return this;
        }
        public String getReplicationHealth() {
            return this.replicationHealth;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setReplicationInstanceId(String replicationInstanceId) {
            this.replicationInstanceId = replicationInstanceId;
            return this;
        }
        public String getReplicationInstanceId() {
            return this.replicationInstanceId;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setReplicationInstanceName(String replicationInstanceName) {
            this.replicationInstanceName = replicationInstanceName;
            return this;
        }
        public String getReplicationInstanceName() {
            return this.replicationInstanceName;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setReplicationStrategy(DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityReplicationStrategy replicationStrategy) {
            this.replicationStrategy = replicationStrategy;
            return this;
        }
        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntityReplicationStrategy getReplicationStrategy() {
            return this.replicationStrategy;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setSitePairId(String sitePairId) {
            this.sitePairId = sitePairId;
            return this;
        }
        public String getSitePairId() {
            return this.sitePairId;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setSourceInstanceId(String sourceInstanceId) {
            this.sourceInstanceId = sourceInstanceId;
            return this;
        }
        public String getSourceInstanceId() {
            return this.sourceInstanceId;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setSourceInstanceName(String sourceInstanceName) {
            this.sourceInstanceName = sourceInstanceName;
            return this;
        }
        public String getSourceInstanceName() {
            return this.sourceInstanceName;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setStartProtectTimestamp(String startProtectTimestamp) {
            this.startProtectTimestamp = startProtectTimestamp;
            return this;
        }
        public String getStartProtectTimestamp() {
            return this.startProtectTimestamp;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setTargetInstanceId(String targetInstanceId) {
            this.targetInstanceId = targetInstanceId;
            return this;
        }
        public String getTargetInstanceId() {
            return this.targetInstanceId;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setTargetInstanceName(String targetInstanceName) {
            this.targetInstanceName = targetInstanceName;
            return this;
        }
        public String getTargetInstanceName() {
            return this.targetInstanceName;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setTestRecoveredInstanceId(String testRecoveredInstanceId) {
            this.testRecoveredInstanceId = testRecoveredInstanceId;
            return this;
        }
        public String getTestRecoveredInstanceId() {
            return this.testRecoveredInstanceId;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setTestRecoveredInstanceName(String testRecoveredInstanceName) {
            this.testRecoveredInstanceName = testRecoveredInstanceName;
            return this;
        }
        public String getTestRecoveredInstanceName() {
            return this.testRecoveredInstanceName;
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class DescribeProtectionEntitiesResponseBodyProtectionEntities extends TeaModel {
        /**
         * <p>The list of protection instances.</p>
         */
        @NameInMap("ProtectionEntity")
        public java.util.List<DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity> protectionEntity;

        public static DescribeProtectionEntitiesResponseBodyProtectionEntities build(java.util.Map<String, ?> map) throws Exception {
            DescribeProtectionEntitiesResponseBodyProtectionEntities self = new DescribeProtectionEntitiesResponseBodyProtectionEntities();
            return TeaModel.build(map, self);
        }

        public DescribeProtectionEntitiesResponseBodyProtectionEntities setProtectionEntity(java.util.List<DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity> protectionEntity) {
            this.protectionEntity = protectionEntity;
            return this;
        }
        public java.util.List<DescribeProtectionEntitiesResponseBodyProtectionEntitiesProtectionEntity> getProtectionEntity() {
            return this.protectionEntity;
        }

    }

}
