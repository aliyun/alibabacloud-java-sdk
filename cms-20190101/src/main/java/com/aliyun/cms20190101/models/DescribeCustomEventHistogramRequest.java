// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DescribeCustomEventHistogramRequest extends TeaModel {
    /**
     * <p>The end time.</p>
     * <p>The time is a UNIX timestamp that represents the number of milliseconds that have elapsed since January 1, 1970.</p>
     * 
     * <strong>example:</strong>
     * <p>1552220485596</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The event ID.</p>
     * 
     * <strong>example:</strong>
     * <p>123</p>
     */
    @NameInMap("EventId")
    public String eventId;

    /**
     * <p>The application group ID.</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <p>The event level. Valid values:</p>
     * <ul>
     * <li>CRITICAL: Critical.</li>
     * <li>WARN: Warning.</li>
     * <li>INFO: Information.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CRITICAL</p>
     */
    @NameInMap("Level")
    public String level;

    /**
     * <p>The event name.</p>
     * 
     * <strong>example:</strong>
     * <p>BucketIngressBandwidth</p>
     */
    @NameInMap("Name")
    public String name;

    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The keywords used to search the event content.</p>
     * <ul>
     * <li>If the event content you want to search contains A and B, you can search for A and B.</li>
     * <li>If the event content you want to search contains A or B, you can search for A or B.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cms</p>
     */
    @NameInMap("SearchKeywords")
    public String searchKeywords;

    /**
     * <p>The start time.</p>
     * <p>The time is a UNIX timestamp that represents the number of milliseconds that have elapsed since January 1, 1970.</p>
     * 
     * <strong>example:</strong>
     * <p>1552209685596</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    public static DescribeCustomEventHistogramRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeCustomEventHistogramRequest self = new DescribeCustomEventHistogramRequest();
        return TeaModel.build(map, self);
    }

    public DescribeCustomEventHistogramRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public DescribeCustomEventHistogramRequest setEventId(String eventId) {
        this.eventId = eventId;
        return this;
    }
    public String getEventId() {
        return this.eventId;
    }

    public DescribeCustomEventHistogramRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

    public DescribeCustomEventHistogramRequest setLevel(String level) {
        this.level = level;
        return this;
    }
    public String getLevel() {
        return this.level;
    }

    public DescribeCustomEventHistogramRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public DescribeCustomEventHistogramRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeCustomEventHistogramRequest setSearchKeywords(String searchKeywords) {
        this.searchKeywords = searchKeywords;
        return this;
    }
    public String getSearchKeywords() {
        return this.searchKeywords;
    }

    public DescribeCustomEventHistogramRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

}
