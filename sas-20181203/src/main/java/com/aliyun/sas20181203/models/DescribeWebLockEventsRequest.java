// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeWebLockEventsRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("AliUid")
    public Long aliUid;

    /**
     * <strong>example:</strong>
     * <p>26842</p>
     */
    @NameInMap("Bid")
    public String bid;

    /**
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <strong>example:</strong>
     * <p>n</p>
     */
    @NameInMap("Dealed")
    public String dealed;

    /**
     * <strong>example:</strong>
     * <p>3555953980</p>
     */
    @NameInMap("EventIds")
    public String eventIds;

    /**
     * <strong>example:</strong>
     * <p>异常修改文件</p>
     */
    @NameInMap("EventName")
    public String eventName;

    /**
     * <strong>example:</strong>
     * <p>sas</p>
     */
    @NameInMap("From")
    public String from;

    /**
     * <strong>example:</strong>
     * <p>1657244824669</p>
     */
    @NameInMap("GmtEventEndTs")
    public Long gmtEventEndTs;

    /**
     * <strong>example:</strong>
     * <p>1657244824669</p>
     */
    @NameInMap("GmtEventStartTs")
    public Long gmtEventStartTs;

    /**
     * <strong>example:</strong>
     * <p>18768</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <strong>example:</strong>
     * <p>medium</p>
     */
    @NameInMap("Level")
    public String level;

    /**
     * <strong>example:</strong>
     * <p>whitelist</p>
     */
    @NameInMap("Operation")
    public String operation;

    /**
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <strong>example:</strong>
     * <p>cron</p>
     */
    @NameInMap("ProcessName")
    public String processName;

    /**
     * <strong>example:</strong>
     * <p>test-ecs</p>
     */
    @NameInMap("Remark")
    public String remark;

    /**
     * <strong>example:</strong>
     * <p>1,2</p>
     */
    @NameInMap("StatusList")
    public String statusList;

    /**
     * <strong>example:</strong>
     * <p>3897941</p>
     */
    @NameInMap("Tag")
    public String tag;

    /**
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TimeBegin")
    public Long timeBegin;

    /**
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TimeEnd")
    public Long timeEnd;

    /**
     * <strong>example:</strong>
     * <p>49e25e0f-bb51-4a5a-a1b3-13a4ddaa****</p>
     */
    @NameInMap("Uuid")
    public String uuid;

    /**
     * <strong>example:</strong>
     * <p>bb5d2484-f10e-450d-8917-3e79667e****,0e7c2fcd-7100-42c7-a21a-db6e4f32****</p>
     */
    @NameInMap("Uuids")
    public String uuids;

    public static DescribeWebLockEventsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeWebLockEventsRequest self = new DescribeWebLockEventsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeWebLockEventsRequest setAliUid(Long aliUid) {
        this.aliUid = aliUid;
        return this;
    }
    public Long getAliUid() {
        return this.aliUid;
    }

    public DescribeWebLockEventsRequest setBid(String bid) {
        this.bid = bid;
        return this;
    }
    public String getBid() {
        return this.bid;
    }

    public DescribeWebLockEventsRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public DescribeWebLockEventsRequest setDealed(String dealed) {
        this.dealed = dealed;
        return this;
    }
    public String getDealed() {
        return this.dealed;
    }

    public DescribeWebLockEventsRequest setEventIds(String eventIds) {
        this.eventIds = eventIds;
        return this;
    }
    public String getEventIds() {
        return this.eventIds;
    }

    public DescribeWebLockEventsRequest setEventName(String eventName) {
        this.eventName = eventName;
        return this;
    }
    public String getEventName() {
        return this.eventName;
    }

    public DescribeWebLockEventsRequest setFrom(String from) {
        this.from = from;
        return this;
    }
    public String getFrom() {
        return this.from;
    }

    public DescribeWebLockEventsRequest setGmtEventEndTs(Long gmtEventEndTs) {
        this.gmtEventEndTs = gmtEventEndTs;
        return this;
    }
    public Long getGmtEventEndTs() {
        return this.gmtEventEndTs;
    }

    public DescribeWebLockEventsRequest setGmtEventStartTs(Long gmtEventStartTs) {
        this.gmtEventStartTs = gmtEventStartTs;
        return this;
    }
    public Long getGmtEventStartTs() {
        return this.gmtEventStartTs;
    }

    public DescribeWebLockEventsRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

    public DescribeWebLockEventsRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeWebLockEventsRequest setLevel(String level) {
        this.level = level;
        return this;
    }
    public String getLevel() {
        return this.level;
    }

    public DescribeWebLockEventsRequest setOperation(String operation) {
        this.operation = operation;
        return this;
    }
    public String getOperation() {
        return this.operation;
    }

    public DescribeWebLockEventsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeWebLockEventsRequest setProcessName(String processName) {
        this.processName = processName;
        return this;
    }
    public String getProcessName() {
        return this.processName;
    }

    public DescribeWebLockEventsRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public DescribeWebLockEventsRequest setStatusList(String statusList) {
        this.statusList = statusList;
        return this;
    }
    public String getStatusList() {
        return this.statusList;
    }

    public DescribeWebLockEventsRequest setTag(String tag) {
        this.tag = tag;
        return this;
    }
    public String getTag() {
        return this.tag;
    }

    public DescribeWebLockEventsRequest setTimeBegin(Long timeBegin) {
        this.timeBegin = timeBegin;
        return this;
    }
    public Long getTimeBegin() {
        return this.timeBegin;
    }

    public DescribeWebLockEventsRequest setTimeEnd(Long timeEnd) {
        this.timeEnd = timeEnd;
        return this;
    }
    public Long getTimeEnd() {
        return this.timeEnd;
    }

    public DescribeWebLockEventsRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

    public DescribeWebLockEventsRequest setUuids(String uuids) {
        this.uuids = uuids;
        return this;
    }
    public String getUuids() {
        return this.uuids;
    }

}
