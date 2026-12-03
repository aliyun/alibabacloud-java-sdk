// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starrocks20221019.models;

import com.aliyun.tea.*;

public class ListOperationHistoryRequest extends TeaModel {
    /**
     * <p>The end time of the operation. The time is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1742179008000</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>c-b25e21e24388****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The operation ID.</p>
     * 
     * <strong>example:</strong>
     * <p>op-f49743caa809****</p>
     */
    @NameInMap("OperationId")
    public String operationId;

    /**
     * <p>The operation status. Valid values:</p>
     * <ul>
     * <li>COMPLETED: completed</li>
     * <li>TERMINATED: terminated</li>
     * <li>HUMAN_PROCESSING: pending manual processing</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>COMPLETED</p>
     */
    @NameInMap("OperationStatus")
    public String operationStatus;

    /**
     * <p>The operation type. Valid values:</p>
     * <ul>
     * <li>trial_to_official: upgrade from the trial edition to the standard edition</li>
     * <li>upgrade_version: version upgrade</li>
     * <li>update_configuration: configuration update</li>
     * <li>update_public_network_status: update the public network status</li>
     * <li>create_cluster: create a cluster</li>
     * <li>delete_cluster: delete a cluster</li>
     * <li>disable_cluster: stop a cluster</li>
     * <li>enable_cluster: recover a cluster</li>
     * <li>restart_cluster: restart a cluster</li>
     * <li>migrate_cluster: migrate a cluster</li>
     * <li>renew_cluster: cluster renewal</li>
     * <li>modify_charge_type: change the billing method</li>
     * <li>UPGRADE: upgrade a cluster</li>
     * <li>DOWNGRADE: downgrade a cluster</li>
     * <li>create_node_group: create a node group</li>
     * <li>delete_node_group: delete a node group</li>
     * <li>disable_node_group: stop a node group</li>
     * <li>enable_node_group: recover a node group</li>
     * <li>sre_operation: perform O&amp;M on a cluster</li>
     * <li>resource_change: resource change</li>
     * <li>disable_postpaid_resource: disable pay-as-you-go resources</li>
     * <li>enable_postpaid_resource: recover pay-as-you-go resources</li>
     * <li>restart_node_group: restart a compute group</li>
     * <li>enable_ha_cluster: enable high availability (HA) for a cluster to keep it active</li>
     * <li>restart_node: restart a node</li>
     * <li>backup: data backup</li>
     * <li>delete_backup: delete a data backup</li>
     * <li>cancel_backup_task: cancel a data backup task</li>
     * <li>modify_timezone: change the system time zone</li>
     * <li>restore: recover data</li>
     * <li>switch_az: switch the primary and secondary active zones</li>
     * <li>rollback_upgrade_version: roll back a version upgrade</li>
     * <li>scale_out_fe: scale out FE nodes</li>
     * <li>scale_in_fe: scale in FE nodes</li>
     * <li>upgrade_fe_cu: upgrade FE CU specifications</li>
     * <li>downgrade_fe_cu: decrease the quota of FE CU specifications</li>
     * <li>increase_fe_disk_size: increase the FE disk size</li>
     * <li>decrease_fe_disk_size: decrease the FE disk size</li>
     * <li>increase_fe_disk_number: increase the number of FE disks</li>
     * <li>decrease_fe_disk_number: decrease the number of FE disks</li>
     * <li>upgrade_fe_disk_performance_level: upgrade the FE disk performance level (PL)</li>
     * <li>downgrade_fe_disk_performance_level: decrease the quota of the FE disk performance level (PL)</li>
     * <li>create_agent: create an agent</li>
     * <li>upgrade_agent_cu: upgrade agent CU specifications</li>
     * <li>scale_out_be: scale out BE nodes</li>
     * <li>scale_in_be: scale in BE nodes</li>
     * <li>upgrade_be_cu: upgrade BE CU specifications</li>
     * <li>downgrade_be_cu: decrease the quota of BE CU specifications</li>
     * <li>increase_be_disk_size: increase the BE disk size</li>
     * <li>decrease_be_disk_size: decrease the BE disk size</li>
     * <li>increase_be_disk_number: increase the number of BE disks</li>
     * <li>decrease_be_disk_number: decrease the number of BE disks</li>
     * <li>upgrade_be_disk_performance_level: upgrade the BE disk performance level (PL)</li>
     * <li>downgrade_be_disk_performance_level: decrease the quota of the BE disk performance level (PL)</li>
     * <li>upgrade_be_spec_type: upgrade the BE specification type</li>
     * <li>downgrade_be_spec_type: decrease the quota of the BE specification type</li>
     * <li>scale_out_cn: scale out CN nodes</li>
     * <li>scale_in_cn: scale in CN nodes</li>
     * <li>upgrade_cn_cu: upgrade CN CU specifications</li>
     * <li>downgrade_cn_cu: decrease the quota of CN CU specifications</li>
     * <li>increase_cn_disk_size: increase the CN disk size</li>
     * <li>decrease_cn_disk_size: decrease the CN disk size</li>
     * <li>increase_cn_disk_number: increase the number of CN disks</li>
     * <li>decrease_cn_disk_number: decrease the number of CN disks</li>
     * <li>upgrade_cn_disk_performance: upgrade the CN disk performance level (PL)</li>
     * <li>downgrade_cn_disk_performance: decrease the quota of the CN disk performance level (PL)</li>
     * <li>upgrade_cn_spec_type: upgrade the CN specification type</li>
     * <li>downgrade_cn_spec_type: decrease the quota of the CN specification type</li>
     * <li>elastic_scale_out_cn: elastically scale out CN nodes</li>
     * <li>elastic_scale_in_cn: elastically scale in CN nodes</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>update_configuration</p>
     */
    @NameInMap("OperationType")
    public String operationType;

    /**
     * <p>The page number. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page in a paging query. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The start time of the operation. The time is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1742179008000</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    public static ListOperationHistoryRequest build(java.util.Map<String, ?> map) throws Exception {
        ListOperationHistoryRequest self = new ListOperationHistoryRequest();
        return TeaModel.build(map, self);
    }

    public ListOperationHistoryRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public ListOperationHistoryRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ListOperationHistoryRequest setOperationId(String operationId) {
        this.operationId = operationId;
        return this;
    }
    public String getOperationId() {
        return this.operationId;
    }

    public ListOperationHistoryRequest setOperationStatus(String operationStatus) {
        this.operationStatus = operationStatus;
        return this;
    }
    public String getOperationStatus() {
        return this.operationStatus;
    }

    public ListOperationHistoryRequest setOperationType(String operationType) {
        this.operationType = operationType;
        return this;
    }
    public String getOperationType() {
        return this.operationType;
    }

    public ListOperationHistoryRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListOperationHistoryRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListOperationHistoryRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

}
