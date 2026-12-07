// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ons20190214.models;

import com.aliyun.tea.*;

public class OnsDLQMessagePageQueryByGroupIdRequest extends TeaModel {
    /**
     * <p>The start timestamp of the query range. Unit: milliseconds.
     * When you retrieve subsequent messages by using <strong>TaskId</strong>, the value of this parameter does not take effect. The start time specified in the first query is used by default.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1570723200000</p>
     */
    @NameInMap("BeginTime")
    public Long beginTime;

    /**
     * <p>The current page number of messages to retrieve. The value starts from 1 and increments. The maximum value is 50. The page number cannot exceed the maximum number of pages when you retrieve messages.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The end timestamp of the query range. Unit: milliseconds.
     * When you retrieve subsequent messages by using <strong>TaskId</strong>, the value of this parameter does not take effect. The end time specified in the first query is used by default.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1570809600000</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The ID of the consumer group to be queried.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>GID_test_group_id</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <p>The instance ID corresponding to the messages to be queried.</p>
     * 
     * <strong>example:</strong>
     * <p>MQ_INST_111111111111_DOxxxxxx</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The maximum number of messages to display per page during paging. Default value: 20. Minimum value: 5. Maximum value: 50.
     * When you retrieve subsequent messages by using <strong>TaskId</strong>, the settings of this parameter do not take effect. The number of messages per page specified in the first query is used by default.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the query task. This parameter is not required for the first query but is required for retrieving subsequent messages. You can obtain this field from the result of the previous query.</p>
     * 
     * <strong>example:</strong>
     * <p>0BC1310300002A9F000021E4D7A48346</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static OnsDLQMessagePageQueryByGroupIdRequest build(java.util.Map<String, ?> map) throws Exception {
        OnsDLQMessagePageQueryByGroupIdRequest self = new OnsDLQMessagePageQueryByGroupIdRequest();
        return TeaModel.build(map, self);
    }

    public OnsDLQMessagePageQueryByGroupIdRequest setBeginTime(Long beginTime) {
        this.beginTime = beginTime;
        return this;
    }
    public Long getBeginTime() {
        return this.beginTime;
    }

    public OnsDLQMessagePageQueryByGroupIdRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public OnsDLQMessagePageQueryByGroupIdRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public OnsDLQMessagePageQueryByGroupIdRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

    public OnsDLQMessagePageQueryByGroupIdRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public OnsDLQMessagePageQueryByGroupIdRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public OnsDLQMessagePageQueryByGroupIdRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
