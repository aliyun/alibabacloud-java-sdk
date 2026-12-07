// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ice20201109.models;

import com.aliyun.tea.*;

public class ListAlertsRequest extends TeaModel {
    /**
     * <p>Filters alerts by category. Pass the category identifier numbers, separated by commas. Valid values:</p>
     * <ul>
     * <li>0: Scheduling error (SchedulingError).</li>
     * <li>1: Playback alert (PlayBackWarning).</li>
     * <li>2: Information (Info).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Category")
    public String category;

    /**
     * <p>The end time.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-11-22T16:10:45Z</p>
     */
    @NameInMap("GmtEnd")
    public String gmtEnd;

    /**
     * <p>The start time.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-11-21T16:10:45Z</p>
     */
    @NameInMap("GmtStart")
    public String gmtStart;

    /**
     * <p>The current page number. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNo")
    public Integer pageNo;

    /**
     * <p>The page size.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ARN of the resource to which the alert belongs. The server performs an exact match query based on the entire string. A source resource ARN is in the format of acs:ims:mediaWeaver:<regionId>:<userId>:vodSource/<sourceLocationName>/<sourceName> (use liveSource for live sources). A program resource ARN is in the format of acs:ims:mediaWeaver:<regionId>:<userId>:program/<channelName>/<programName>. Image quality consistency alerts between a source and a program are recorded under the program resource. To query alerts by channel, use ListChannelAlerts.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ims:mediaWeaver:<regionId>:<userId>:program/<channelName>/<programName></p>
     */
    @NameInMap("ResourceArn")
    public String resourceArn;

    /**
     * <p>The sorting parameter. By default, alerts are sorted in descending order of creation time.</p>
     * 
     * <strong>example:</strong>
     * <p>asc</p>
     */
    @NameInMap("SortBy")
    public String sortBy;

    /**
     * <p>Sorts the results by modification time.</p>
     * 
     * <strong>example:</strong>
     * <p>asc</p>
     */
    @NameInMap("SortByModifiedTime")
    public String sortByModifiedTime;

    public static ListAlertsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAlertsRequest self = new ListAlertsRequest();
        return TeaModel.build(map, self);
    }

    public ListAlertsRequest setCategory(String category) {
        this.category = category;
        return this;
    }
    public String getCategory() {
        return this.category;
    }

    public ListAlertsRequest setGmtEnd(String gmtEnd) {
        this.gmtEnd = gmtEnd;
        return this;
    }
    public String getGmtEnd() {
        return this.gmtEnd;
    }

    public ListAlertsRequest setGmtStart(String gmtStart) {
        this.gmtStart = gmtStart;
        return this;
    }
    public String getGmtStart() {
        return this.gmtStart;
    }

    public ListAlertsRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }
    public Integer getPageNo() {
        return this.pageNo;
    }

    public ListAlertsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListAlertsRequest setResourceArn(String resourceArn) {
        this.resourceArn = resourceArn;
        return this;
    }
    public String getResourceArn() {
        return this.resourceArn;
    }

    public ListAlertsRequest setSortBy(String sortBy) {
        this.sortBy = sortBy;
        return this;
    }
    public String getSortBy() {
        return this.sortBy;
    }

    public ListAlertsRequest setSortByModifiedTime(String sortByModifiedTime) {
        this.sortByModifiedTime = sortByModifiedTime;
        return this;
    }
    public String getSortByModifiedTime() {
        return this.sortByModifiedTime;
    }

}
