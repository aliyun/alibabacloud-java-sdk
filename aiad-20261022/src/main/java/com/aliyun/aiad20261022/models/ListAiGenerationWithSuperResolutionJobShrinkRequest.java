// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class ListAiGenerationWithSuperResolutionJobShrinkRequest extends TeaModel {
    /**
     * <p>The upper limit of the creation time, inclusive. Specify the time in the ISO 8601 standard with a time zone. The value cannot be earlier than StartTime.</p>
     * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-17T08:00:00Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The page number. Pages start from 1. Default value: 1. The pagination offset, which is calculated by using the formula (PageNumber - 1) × PageSize, cannot exceed 2147483647.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of tasks to return on each page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The lower limit of the creation time, inclusive. Specify the time in the ISO 8601 standard with a time zone.</p>
     * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-17T00:00:00Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    /**
     * <p>Filters tasks by status. You can specify up to four statuses. If you omit this parameter or pass an empty array, tasks of all statuses are queried.</p>
     */
    @NameInMap("Statuses")
    public String statusesShrink;

    /**
     * <p>The ID of the team that defines the query scope. Only teams under the current account are supported. If you omit this parameter, the default team is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456_default</p>
     */
    @NameInMap("TeamId")
    public String teamId;

    /**
     * <p>The language for error messages when a request fails. Valid values: zh-CN (Simplified Chinese) and en-US (English). Default value: zh-CN. The ErrorMessage for a failed task is always in English.</p>
     * 
     * <strong>example:</strong>
     * <p>zh-CN</p>
     */
    @NameInMap("YikeLang")
    public String yikeLang;

    public static ListAiGenerationWithSuperResolutionJobShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAiGenerationWithSuperResolutionJobShrinkRequest self = new ListAiGenerationWithSuperResolutionJobShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListAiGenerationWithSuperResolutionJobShrinkRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public ListAiGenerationWithSuperResolutionJobShrinkRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListAiGenerationWithSuperResolutionJobShrinkRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListAiGenerationWithSuperResolutionJobShrinkRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public ListAiGenerationWithSuperResolutionJobShrinkRequest setStatusesShrink(String statusesShrink) {
        this.statusesShrink = statusesShrink;
        return this;
    }
    public String getStatusesShrink() {
        return this.statusesShrink;
    }

    public ListAiGenerationWithSuperResolutionJobShrinkRequest setTeamId(String teamId) {
        this.teamId = teamId;
        return this;
    }
    public String getTeamId() {
        return this.teamId;
    }

    public ListAiGenerationWithSuperResolutionJobShrinkRequest setYikeLang(String yikeLang) {
        this.yikeLang = yikeLang;
        return this;
    }
    public String getYikeLang() {
        return this.yikeLang;
    }

}
