// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeWebLockEventsRequest extends TeaModel {
    /**
     * <p>The UID of the Alibaba Cloud account. This parameter is automatically populated by the POP gateway based on the caller identity. If you explicitly specify a value, the specified value is used. If this parameter is empty, an invalid parameter error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("AliUid")
    public Long aliUid;

    /**
     * <p>The channel BID. This parameter is automatically populated by the POP gateway based on the caller identity and is not consumed by this operation. Valid values:</p>
     * <ul>
     * <li><strong>26842</strong>: China site.</li>
     * <li><strong>26888</strong>: International site.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>26842</p>
     */
    @NameInMap("Bid")
    public String bid;

    /**
     * <p>The page number of the returned page. Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>Specifies whether the queried web tamper-proofing events are handled. Valid values:</p>
     * <ul>
     * <li><strong>n</strong>: Not handled.</li>
     * <li><strong>y</strong>: Handled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>n</p>
     */
    @NameInMap("Dealed")
    public String dealed;

    /**
     * <p>Reserved parameter. This operation does not consume this parameter, and any value does not affect the query result. The event IDs are consumed by the ModifyWebLockOperateEvents operation. Separate multiple event IDs with commas (,).</p>
     * 
     * <strong>example:</strong>
     * <p>3555953980</p>
     */
    @NameInMap("EventIds")
    public String eventIds;

    /**
     * <p>The name of the web tamper-proofing event. Fuzzy match is supported. You can specify a partial string of the full event name. Valid values:</p>
     * <ul>
     * <li><strong>异常添加文件</strong>: Abnormal file addition event.</li>
     * <li><strong>异常修改文件</strong>: Abnormal file modification event.</li>
     * <li><strong>异常删除文件</strong>: Abnormal file deletion event.<blockquote>
     * <p>If the language is set to English (Lang=en), the valid values are <strong>File Added</strong>, <strong>File Modified</strong>, and <strong>File Deleted</strong>. If you specify a value that does not match any event, an empty list is returned.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>异常修改文件</p>
     */
    @NameInMap("EventName")
    public String eventName;

    /**
     * <p>Reserved parameter. This operation does not consume this parameter, and any value does not affect the query result. The data source identifier. Set the value to <strong>sas</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>sas</p>
     */
    @NameInMap("From")
    public String from;

    /**
     * <p>Reserved parameter. This operation does not consume this parameter, and any value does not affect the query result. The end time of the event occurrence range used by the web tamper-proofing event statistics operation. The value is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1657244824669</p>
     */
    @NameInMap("GmtEventEndTs")
    public Long gmtEventEndTs;

    /**
     * <p>Reserved parameter. This operation does not consume this parameter, and any value does not affect the query result. The start time of the event occurrence range used by the web tamper-proofing event statistics operation. The value is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1657244824669</p>
     */
    @NameInMap("GmtEventStartTs")
    public Long gmtEventStartTs;

    /**
     * <p>The IDs of the asset groups. Separate multiple IDs with commas (,).</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeAllGroups~~">DescribeAllGroups</a> operation to query the asset group IDs.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>18768</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The vulnerability priority of the event. Separate multiple priorities with commas (,). Only <strong>medium</strong> (medium-risk) is supported. The specified value must include medium. Otherwise, an empty list is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>medium</p>
     */
    @NameInMap("Level")
    public String level;

    /**
     * <p>Reserved parameter. This operation does not consume this parameter, and any value does not affect the query result. The event handling operation type is consumed by the ModifyWebLockOperateEvents operation. Valid values:</p>
     * <ul>
     * <li><strong>mark_mis_info</strong>: Mark as false positive.</li>
     * <li><strong>rm_mark_mis_info</strong>: Unmark as false positive.</li>
     * <li><strong>offline_handled</strong>: Handled offline.</li>
     * <li><strong>whitelist</strong>: Add to whitelist.</li>
     * <li><strong>rm_whitelist</strong>: Remove from whitelist.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>whitelist</p>
     */
    @NameInMap("Operation")
    public String operation;

    /**
     * <p>The number of tamper-proofing events to return on each page during a paged query. Default value: <strong>10</strong>. If you specify a value less than or equal to 0 or greater than 1,000,000, the default value 10 is used.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>Reserved parameter. This operation does not consume this parameter, and any value does not affect the query result. The name of the process.</p>
     * 
     * <strong>example:</strong>
     * <p>cron</p>
     */
    @NameInMap("ProcessName")
    public String processName;

    /**
     * <p>The name of the asset.</p>
     * <blockquote>
     * <p>Call the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to query the asset name.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>test-ecs</p>
     */
    @NameInMap("Remark")
    public String remark;

    /**
     * <p>The statuses of the events. Separate multiple statuses with commas (,). Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: Not handled.</li>
     * <li><strong>2</strong>: Ignored.</li>
     * <li><strong>4</strong>: Handled offline.</li>
     * <li><strong>8</strong>: False positive.</li>
     * <li><strong>10</strong>: Added to whitelist.</li>
     * <li><strong>16</strong>: Handling.</li>
     * <li><strong>32</strong>: Defended.</li>
     * <li><strong>64</strong>: Invalidated.</li>
     * <li><strong>128</strong>: Deleted.</li>
     * <li><strong>512</strong>: Automatically handled.<blockquote>
     * <p>If both Dealed and StatusList are specified, the intersection of the corresponding status sets is used.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1,2</p>
     */
    @NameInMap("StatusList")
    public String statusList;

    /**
     * <p>The IDs of the asset tags. Separate multiple IDs with commas (,).</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeGroupedTags~~">DescribeGroupedTags</a> operation to query the asset tag IDs.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>3897941</p>
     */
    @NameInMap("Tag")
    public String tag;

    /**
     * <p>Reserved parameter. This operation does not consume this parameter, and any value does not affect the query result.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TimeBegin")
    public Long timeBegin;

    /**
     * <p>Reserved parameter. This operation does not consume this parameter, and any value does not affect the query result.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TimeEnd")
    public Long timeEnd;

    /**
     * <p>Reserved parameter. This operation does not consume this parameter, and any value does not affect the query result. The UUID of the asset instance.</p>
     * 
     * <strong>example:</strong>
     * <p>49e25e0f-bb51-4a5a-a1b3-13a4ddaa****</p>
     */
    @NameInMap("Uuid")
    public String uuid;

    /**
     * <p>Reserved parameter. This operation does not consume this parameter, and any value does not affect the query result. The UUIDs of the asset instances. Separate multiple UUIDs with commas (,).</p>
     * 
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
