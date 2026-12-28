// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class OperateWebLockFileEventsRequest extends TeaModel {
    /**
     * <p>Specifies whether to process all events. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: Yes.</li>
     * <li><strong>0</strong>: No.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("DealAll")
    public Integer dealAll;

    /**
     * <p>The list of alert event IDs.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("EventIds")
    public java.util.List<Long> eventIds;

    /**
     * <p>Specifies the processing method for the alert event. Valid values:</p>
     * <ul>
     * <li><strong>mark_mis_info</strong>: Marks the event as a false positive.</li>
     * <li><strong>rm_mark_mis_info</strong>: Unmarks the false positive.</li>
     * <li><strong>offline_handled</strong>: Indicates that the event is processed offline.</li>
     * <li><strong>whitelist</strong>: Adds the event to the whitelist.</li>
     * <li><strong>rm_whitelist</strong>: Removes the event from the whitelist.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>whitelist</p>
     */
    @NameInMap("OperationCode")
    public String operationCode;

    /**
     * <p>The ID of the Resource Directory member account (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static OperateWebLockFileEventsRequest build(java.util.Map<String, ?> map) throws Exception {
        OperateWebLockFileEventsRequest self = new OperateWebLockFileEventsRequest();
        return TeaModel.build(map, self);
    }

    public OperateWebLockFileEventsRequest setDealAll(Integer dealAll) {
        this.dealAll = dealAll;
        return this;
    }
    public Integer getDealAll() {
        return this.dealAll;
    }

    public OperateWebLockFileEventsRequest setEventIds(java.util.List<Long> eventIds) {
        this.eventIds = eventIds;
        return this;
    }
    public java.util.List<Long> getEventIds() {
        return this.eventIds;
    }

    public OperateWebLockFileEventsRequest setOperationCode(String operationCode) {
        this.operationCode = operationCode;
        return this;
    }
    public String getOperationCode() {
        return this.operationCode;
    }

    public OperateWebLockFileEventsRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
