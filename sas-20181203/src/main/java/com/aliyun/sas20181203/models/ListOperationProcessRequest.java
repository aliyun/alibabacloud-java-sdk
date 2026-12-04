// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListOperationProcessRequest extends TeaModel {
    /**
     * <p>The ID of the check item filtered in real-time mode. This parameter takes effect only when Realtime is set to true.</p>
     * 
     * <strong>example:</strong>
     * <p>133</p>
     */
    @NameInMap("CheckId")
    public Long checkId;

    /**
     * <p>The page number of the current page displayed during paging in a paged query.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The end time of the query based on the task completion time. Unit: milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1635575219000</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The instance ID of the asset filtered in real-time mode. This parameter takes effect only when Realtime is set to true.</p>
     * 
     * <strong>example:</strong>
     * <p>i-example001</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The page size.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>Specifies whether to query real-time check tasks. A value of true indicates that real-time tasks are queried. A value of false or an empty value indicates that the original task query is used.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Realtime")
    public Boolean realtime;

    /**
     * <p>The ID of the member accounts in the resource folder. The member accounts are Alibaba Cloud accounts.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The identifier of the cloud service that triggers the filter in real-time mode. This parameter takes effect only when Realtime is set to true.</p>
     * 
     * <strong>example:</strong>
     * <p>Ecs</p>
     */
    @NameInMap("ServiceName")
    public String serviceName;

    /**
     * <p>The start time of the query based on the task creation time. Unit: milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1680919232000</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    /**
     * <p>The list of task status codes.</p>
     */
    @NameInMap("StatusCodes")
    public java.util.List<Integer> statusCodes;

    /**
     * <p>The list of task IDs.</p>
     */
    @NameInMap("TaskIds")
    public java.util.List<String> taskIds;

    /**
     * <p>The list of task sources.</p>
     */
    @NameInMap("TaskSources")
    public java.util.List<String> taskSources;

    /**
     * <p>The task type. Valid values:</p>
     * <ul>
     * <li>CHECK_ALL: Full check.</li>
     * <li>CHECK_POLICY: Check executed based on the check items of the configured policy.</li>
     * <li>CHECK_SCHEDULE: Scheduled check.</li>
     * <li>CHECK_ITEM: Check executed based on specified check items.</li>
     * <li>CHECK_INSTANCE: Check executed based on specified check items and instances.</li>
     * </ul>
     */
    @NameInMap("TaskTypes")
    public java.util.List<String> taskTypes;

    public static ListOperationProcessRequest build(java.util.Map<String, ?> map) throws Exception {
        ListOperationProcessRequest self = new ListOperationProcessRequest();
        return TeaModel.build(map, self);
    }

    public ListOperationProcessRequest setCheckId(Long checkId) {
        this.checkId = checkId;
        return this;
    }
    public Long getCheckId() {
        return this.checkId;
    }

    public ListOperationProcessRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ListOperationProcessRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public ListOperationProcessRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ListOperationProcessRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListOperationProcessRequest setRealtime(Boolean realtime) {
        this.realtime = realtime;
        return this;
    }
    public Boolean getRealtime() {
        return this.realtime;
    }

    public ListOperationProcessRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ListOperationProcessRequest setServiceName(String serviceName) {
        this.serviceName = serviceName;
        return this;
    }
    public String getServiceName() {
        return this.serviceName;
    }

    public ListOperationProcessRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public ListOperationProcessRequest setStatusCodes(java.util.List<Integer> statusCodes) {
        this.statusCodes = statusCodes;
        return this;
    }
    public java.util.List<Integer> getStatusCodes() {
        return this.statusCodes;
    }

    public ListOperationProcessRequest setTaskIds(java.util.List<String> taskIds) {
        this.taskIds = taskIds;
        return this;
    }
    public java.util.List<String> getTaskIds() {
        return this.taskIds;
    }

    public ListOperationProcessRequest setTaskSources(java.util.List<String> taskSources) {
        this.taskSources = taskSources;
        return this;
    }
    public java.util.List<String> getTaskSources() {
        return this.taskSources;
    }

    public ListOperationProcessRequest setTaskTypes(java.util.List<String> taskTypes) {
        this.taskTypes = taskTypes;
        return this;
    }
    public java.util.List<String> getTaskTypes() {
        return this.taskTypes;
    }

}
