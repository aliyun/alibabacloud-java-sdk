// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DescribeIntelligentGuardTaskInstanceRequest extends TeaModel {
    /**
     * <p>The identifier of the protection type, which is used to filter instances that have protection records of this type. The returned list of protection statuses may still include other protection types for the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>NetOutRatePercentageRaise</p>
     */
    @NameInMap("GuardType")
    public String guardType;

    /**
     * <p>The ID of the protected instance, which is used to filter the specific instance.</p>
     * 
     * <strong>example:</strong>
     * <p>eip-bp1example00000000000</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The page number to return. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The maximum number of instance IDs to return per page. The instance IDs are deduplicated before pagination. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID (UUID) of the intelligent protection task, which is used to filter the instances protected by the task.</p>
     * 
     * <strong>example:</strong>
     * <p>2fdcdb67-1d4c-4182-b5fe-0c13bb870ec4</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static DescribeIntelligentGuardTaskInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeIntelligentGuardTaskInstanceRequest self = new DescribeIntelligentGuardTaskInstanceRequest();
        return TeaModel.build(map, self);
    }

    public DescribeIntelligentGuardTaskInstanceRequest setGuardType(String guardType) {
        this.guardType = guardType;
        return this;
    }
    public String getGuardType() {
        return this.guardType;
    }

    public DescribeIntelligentGuardTaskInstanceRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeIntelligentGuardTaskInstanceRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeIntelligentGuardTaskInstanceRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeIntelligentGuardTaskInstanceRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
