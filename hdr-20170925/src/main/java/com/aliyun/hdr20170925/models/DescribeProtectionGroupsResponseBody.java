// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeProtectionGroupsResponseBody extends TeaModel {
    /**
     * <p>The return code. A value of 200 indicates success. A value of a numeric string corresponding to an error code indicates failure.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The returned message. A value of successful indicates success. A value of an error description indicates failure.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The current page number for paging query. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page for paging query. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The protection groups.</p>
     */
    @NameInMap("ProtectionGroups")
    public DescribeProtectionGroupsResponseBodyProtectionGroups protectionGroups;

    /**
     * <p>The ID of the request. The request ID is generated and passed through by the POP gateway for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>01A20C92-85F8-8883-9741-74FFCEA51C9B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call was successful. If the value is false, the gateway maps the response to an API error based on the Code and Message parameters.</p>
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

    public static DescribeProtectionGroupsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeProtectionGroupsResponseBody self = new DescribeProtectionGroupsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeProtectionGroupsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeProtectionGroupsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeProtectionGroupsResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeProtectionGroupsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeProtectionGroupsResponseBody setProtectionGroups(DescribeProtectionGroupsResponseBodyProtectionGroups protectionGroups) {
        this.protectionGroups = protectionGroups;
        return this;
    }
    public DescribeProtectionGroupsResponseBodyProtectionGroups getProtectionGroups() {
        return this.protectionGroups;
    }

    public DescribeProtectionGroupsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeProtectionGroupsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DescribeProtectionGroupsResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroupEvents extends TeaModel {
        /**
         * <p>The return code. A value of 200 indicates success. A value of a numeric string corresponding to an error code indicates failure.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>ALARM, SET_IMAGE_ID, SET_INSTANCE_TYPE, RECEIVE_META_DATA, SET_USER_AKSK</p>
         * 
         * <strong>example:</strong>
         * <p>ALARM</p>
         */
        @NameInMap("EventType")
        public String eventType;

        /**
         * <p>CRITICAL, WARNING, INFO</p>
         * 
         * <strong>example:</strong>
         * <p>CRITICAL</p>
         */
        @NameInMap("Level")
        public String level;

        /**
         * <p>The event detail parameters. The parameters are in JSON string format.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("Param")
        public String param;

        /**
         * <p>The ID of the associated resource.</p>
         * 
         * <strong>example:</strong>
         * <p>pg-0000000000001</p>
         */
        @NameInMap("RelationId")
        public String relationId;

        public static DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroupEvents build(java.util.Map<String, ?> map) throws Exception {
            DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroupEvents self = new DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroupEvents();
            return TeaModel.build(map, self);
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroupEvents setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroupEvents setEventType(String eventType) {
            this.eventType = eventType;
            return this;
        }
        public String getEventType() {
            return this.eventType;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroupEvents setLevel(String level) {
            this.level = level;
            return this;
        }
        public String getLevel() {
            return this.level;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroupEvents setParam(String param) {
            this.param = param;
            return this;
        }
        public String getParam() {
            return this.param;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroupEvents setRelationId(String relationId) {
            this.relationId = relationId;
            return this;
        }
        public String getRelationId() {
            return this.relationId;
        }

    }

    public static class DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup extends TeaModel {
        /**
         * <p>The list of operations that can be executed on the site pair. CreateProtectionGroup is returned only when the site pair has active zone and secondary zone mappings, vSwitch mappings, and security group mappings at the same time. Otherwise, an empty array is returned.</p>
         */
        @NameInMap("AllowActions")
        public java.util.List<String> allowActions;

        /**
         * <p>The current replication direction. Valid values: FORWARD: forward replication; REVERSED: reverse replication.</p>
         * 
         * <strong>example:</strong>
         * <p>FORWARD</p>
         */
        @NameInMap("Direction")
        public String direction;

        /**
         * <p>The ID of the storage set at the production site.</p>
         * 
         * <strong>example:</strong>
         * <p>ss-000000000002</p>
         */
        @NameInMap("DrStorageSetId")
        public String drStorageSetId;

        /**
         * <p>The name of the storage set at the disaster recovery site.</p>
         * 
         * <strong>example:</strong>
         * <p>ssCluster2</p>
         */
        @NameInMap("DrStorageSetName")
        public String drStorageSetName;

        /**
         * <p>The ID of the drill group.</p>
         * 
         * <strong>example:</strong>
         * <p>dpg-000r5l3n9xnf953359fn</p>
         */
        @NameInMap("DrillGroupId")
        public String drillGroupId;

        /**
         * <p>The error code returned when an exception occurs in the protection group. The error code is in the format of an i18n error code key. Tested values in the production environment include hdr.replicaGroup.ReplicaGroupInInvalidStatus and hdr.replicaGroup.ReplicaGroupNotExist.</p>
         * 
         * <strong>example:</strong>
         * <p>hdr.replicaGroup.ReplicaGroupInInvalidStatus</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The parameters attached to the error code. The parameters are in JSON string format and are used to fill placeholders in the error message.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;replicaGroupId&quot;:&quot;pg-0007l1j3pd3vpljjlpv3&quot;,&quot;status&quot;:&quot;invalid&quot;}</p>
         */
        @NameInMap("ErrorParams")
        public String errorParams;

        /**
         * <p>The list of events for the protection group. The events are stored as JSON strings in the database and are deserialized upon output.</p>
         */
        @NameInMap("Events")
        public java.util.List<DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroupEvents> events;

        /**
         * <p>The progress of full replication. The value is an integer percentage ranging from 0 to 100. This parameter is returned only when the protection group is in the full replication state.</p>
         * 
         * <strong>example:</strong>
         * <p>90</p>
         */
        @NameInMap("FullSyncProgress")
        public Integer fullSyncProgress;

        /**
         * <p>The estimated remaining time for full replication, in seconds. The maximum value is 86400. This parameter is returned only when the protection group is in the full replication state.</p>
         * 
         * <strong>example:</strong>
         * <p>22</p>
         */
        @NameInMap("FullSyncRemainingTime")
        public Long fullSyncRemainingTime;

        /**
         * <p>The start time of full replication. The value is a UNIX timestamp in seconds (UTC). This parameter is returned only when the protection group is in the full replication state.</p>
         * 
         * <strong>example:</strong>
         * <p>1680016800</p>
         */
        @NameInMap("FullSyncStartTime")
        public Long fullSyncStartTime;

        /**
         * <p>The ID of the protection group.</p>
         * 
         * <strong>example:</strong>
         * <p>pg-0006k0i2oc2uokiikou2</p>
         */
        @NameInMap("GroupId")
        public String groupId;

        /**
         * <p>The actual recovery time objective (RTO) of the most recent failover or failback, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>180</p>
         */
        @NameInMap("LastRto")
        public Integer lastRto;

        /**
         * <p>The time of the latest recovery point. The value is a UNIX timestamp in seconds (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>1788488333</p>
         */
        @NameInMap("LatestRecoveryPoint")
        public Long latestRecoveryPoint;

        /**
         * <p>The name of the protection group. The name must be 2 to 128 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>PG-hkg-example</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The number of production instances added to the protection group.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("NumberOfEntities")
        public Integer numberOfEntities;

        /**
         * <p>The zone ID of the production site.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hongkong-d</p>
         */
        @NameInMap("PrimaryZoneId")
        public String primaryZoneId;

        /**
         * <p>The ID of the storage set at the production site.</p>
         * 
         * <strong>example:</strong>
         * <p>ss-000000000001</p>
         */
        @NameInMap("ProductStorageSetId")
        public String productStorageSetId;

        /**
         * <p>The name of the storage set at the production site.</p>
         * 
         * <strong>example:</strong>
         * <p>ssCluster1</p>
         */
        @NameInMap("ProductStorageSetName")
        public String productStorageSetName;

        /**
         * <p>The actual current RPO of the protection group, in seconds. The minimum value is 5.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("RealRpo")
        public Long realRpo;

        /**
         * <p>The maximum replication bandwidth, in Mbit/s. Valid values: 80 to 640. The value must be a multiple of 8. Default value: 640.</p>
         * 
         * <strong>example:</strong>
         * <p>640</p>
         */
        @NameInMap("ReplicaBandwidth")
        public Long replicaBandwidth;

        /**
         * <p>The expected recovery point objective (RPO) of the protection group, in seconds. Valid values: 120 to 604800. Default value in the production environment: 900.</p>
         * 
         * <strong>example:</strong>
         * <p>900</p>
         */
        @NameInMap("Rpo")
        public Long rpo;

        /**
         * <p>The zone ID of the disaster recovery site.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hongkong-c</p>
         */
        @NameInMap("SecondaryZoneId")
        public String secondaryZoneId;

        /**
         * <p>The site pair ID.</p>
         * 
         * <strong>example:</strong>
         * <p>s-0007l1j3pd3vpljjlpv3</p>
         */
        @NameInMap("SitePairId")
        public String sitePairId;

        /**
         * <p>The status of the protection group. Valid values: initial: initializing; addingEntities: adding instances; addingEntitiesError: failed to add instances; removingEntities: removing instances; removingEntitiesError: failed to remove instances; enableReplicating: starting replication; enableReplicatingError: failed to start replication; disableReplicating: stopping replication; disableReplicatingError: failed to stop replication; fullReplicating: performing full replication; replicating: performing incremental replication; replicatingError: replication error; failovering: performing failover; failoverError: failover error; failovered: failover completed; committing: confirming failover; commitError: failover confirmation error; committed: failover confirmation completed; reversedRegistering: performing reverse registration (continuous replication only); reversedRegistered: reverse registration completed (continuous replication only); reversedRegisterError: reverse registration error (continuous replication only); reversedFullReplicating: performing reverse full replication; reversedReplicatingError: reverse replication error; reversedReplicating: performing reverse incremental replication; reversedEnableReplicating: starting reverse replication; reversedEnableReplicatingError: failed to start reverse replication; reversedDisableReplicating: stopping reverse replication; reversedDisableReplicatingError: failed to stop reverse replication; failbacking: performing failback; failbacked: failback completed; failbackError: failback failed.</p>
         * 
         * <strong>example:</strong>
         * <p>initial</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The ID of the task. This parameter is returned when a task is being executed for the protection group. If no task is being executed, this parameter is empty.</p>
         * 
         * <strong>example:</strong>
         * <p>t-000kyewg2qg82ywwy28g</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        /**
         * <p>The total number of target instances created on the disaster recovery side for the protection group.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalTargetInstances")
        public Integer totalTargetInstances;

        public static DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup build(java.util.Map<String, ?> map) throws Exception {
            DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup self = new DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup();
            return TeaModel.build(map, self);
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setAllowActions(java.util.List<String> allowActions) {
            this.allowActions = allowActions;
            return this;
        }
        public java.util.List<String> getAllowActions() {
            return this.allowActions;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setDirection(String direction) {
            this.direction = direction;
            return this;
        }
        public String getDirection() {
            return this.direction;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setDrStorageSetId(String drStorageSetId) {
            this.drStorageSetId = drStorageSetId;
            return this;
        }
        public String getDrStorageSetId() {
            return this.drStorageSetId;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setDrStorageSetName(String drStorageSetName) {
            this.drStorageSetName = drStorageSetName;
            return this;
        }
        public String getDrStorageSetName() {
            return this.drStorageSetName;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setDrillGroupId(String drillGroupId) {
            this.drillGroupId = drillGroupId;
            return this;
        }
        public String getDrillGroupId() {
            return this.drillGroupId;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setErrorParams(String errorParams) {
            this.errorParams = errorParams;
            return this;
        }
        public String getErrorParams() {
            return this.errorParams;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setEvents(java.util.List<DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroupEvents> events) {
            this.events = events;
            return this;
        }
        public java.util.List<DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroupEvents> getEvents() {
            return this.events;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setFullSyncProgress(Integer fullSyncProgress) {
            this.fullSyncProgress = fullSyncProgress;
            return this;
        }
        public Integer getFullSyncProgress() {
            return this.fullSyncProgress;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setFullSyncRemainingTime(Long fullSyncRemainingTime) {
            this.fullSyncRemainingTime = fullSyncRemainingTime;
            return this;
        }
        public Long getFullSyncRemainingTime() {
            return this.fullSyncRemainingTime;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setFullSyncStartTime(Long fullSyncStartTime) {
            this.fullSyncStartTime = fullSyncStartTime;
            return this;
        }
        public Long getFullSyncStartTime() {
            return this.fullSyncStartTime;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setGroupId(String groupId) {
            this.groupId = groupId;
            return this;
        }
        public String getGroupId() {
            return this.groupId;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setLastRto(Integer lastRto) {
            this.lastRto = lastRto;
            return this;
        }
        public Integer getLastRto() {
            return this.lastRto;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setLatestRecoveryPoint(Long latestRecoveryPoint) {
            this.latestRecoveryPoint = latestRecoveryPoint;
            return this;
        }
        public Long getLatestRecoveryPoint() {
            return this.latestRecoveryPoint;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setNumberOfEntities(Integer numberOfEntities) {
            this.numberOfEntities = numberOfEntities;
            return this;
        }
        public Integer getNumberOfEntities() {
            return this.numberOfEntities;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setPrimaryZoneId(String primaryZoneId) {
            this.primaryZoneId = primaryZoneId;
            return this;
        }
        public String getPrimaryZoneId() {
            return this.primaryZoneId;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setProductStorageSetId(String productStorageSetId) {
            this.productStorageSetId = productStorageSetId;
            return this;
        }
        public String getProductStorageSetId() {
            return this.productStorageSetId;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setProductStorageSetName(String productStorageSetName) {
            this.productStorageSetName = productStorageSetName;
            return this;
        }
        public String getProductStorageSetName() {
            return this.productStorageSetName;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setRealRpo(Long realRpo) {
            this.realRpo = realRpo;
            return this;
        }
        public Long getRealRpo() {
            return this.realRpo;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setReplicaBandwidth(Long replicaBandwidth) {
            this.replicaBandwidth = replicaBandwidth;
            return this;
        }
        public Long getReplicaBandwidth() {
            return this.replicaBandwidth;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setRpo(Long rpo) {
            this.rpo = rpo;
            return this;
        }
        public Long getRpo() {
            return this.rpo;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setSecondaryZoneId(String secondaryZoneId) {
            this.secondaryZoneId = secondaryZoneId;
            return this;
        }
        public String getSecondaryZoneId() {
            return this.secondaryZoneId;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setSitePairId(String sitePairId) {
            this.sitePairId = sitePairId;
            return this;
        }
        public String getSitePairId() {
            return this.sitePairId;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup setTotalTargetInstances(Integer totalTargetInstances) {
            this.totalTargetInstances = totalTargetInstances;
            return this;
        }
        public Integer getTotalTargetInstances() {
            return this.totalTargetInstances;
        }

    }

    public static class DescribeProtectionGroupsResponseBodyProtectionGroups extends TeaModel {
        /**
         * <p>The list of protection groups.</p>
         */
        @NameInMap("ProtectionGroup")
        public java.util.List<DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup> protectionGroup;

        public static DescribeProtectionGroupsResponseBodyProtectionGroups build(java.util.Map<String, ?> map) throws Exception {
            DescribeProtectionGroupsResponseBodyProtectionGroups self = new DescribeProtectionGroupsResponseBodyProtectionGroups();
            return TeaModel.build(map, self);
        }

        public DescribeProtectionGroupsResponseBodyProtectionGroups setProtectionGroup(java.util.List<DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup> protectionGroup) {
            this.protectionGroup = protectionGroup;
            return this;
        }
        public java.util.List<DescribeProtectionGroupsResponseBodyProtectionGroupsProtectionGroup> getProtectionGroup() {
            return this.protectionGroup;
        }

    }

}
