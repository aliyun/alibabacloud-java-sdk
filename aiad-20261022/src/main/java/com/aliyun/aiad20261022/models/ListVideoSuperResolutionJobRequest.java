// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class ListVideoSuperResolutionJobRequest extends TeaModel {
    /**
     * <p>The page number. Pages start from 1. Default value: 1. Do not set this parameter to null. The pagination offset, which is calculated by using the formula (PageNumber - 1) × PageSize, cannot exceed 2147483647.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of jobs to return on each page. Valid values: 1 to 100. Default value: 20. Do not set this parameter to null.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The status of the jobs to query. Valid values: CREATED, EXECUTING, FINISHED, and FAILED. You can specify only one status at a time. The value is case-insensitive and leading or trailing spaces are ignored. If this parameter is omitted or an empty string is passed, jobs in all statuses are queried. The value can be up to 32 characters in length and cannot contain control characters.</p>
     * 
     * <strong>example:</strong>
     * <p>FINISHED</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The ID of the team to which the query scope belongs. Only teams under the current account are supported. If this parameter is omitted, the default team is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456_default</p>
     */
    @NameInMap("TeamId")
    public String teamId;

    /**
     * <p>The optional language for displaying error messages, such as zh-CN and en-US. This parameter only affects the displayed text and does not change the error code or job status.</p>
     * 
     * <strong>example:</strong>
     * <p>zh-CN</p>
     */
    @NameInMap("YikeLang")
    public String yikeLang;

    public static ListVideoSuperResolutionJobRequest build(java.util.Map<String, ?> map) throws Exception {
        ListVideoSuperResolutionJobRequest self = new ListVideoSuperResolutionJobRequest();
        return TeaModel.build(map, self);
    }

    public ListVideoSuperResolutionJobRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListVideoSuperResolutionJobRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListVideoSuperResolutionJobRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListVideoSuperResolutionJobRequest setTeamId(String teamId) {
        this.teamId = teamId;
        return this;
    }
    public String getTeamId() {
        return this.teamId;
    }

    public ListVideoSuperResolutionJobRequest setYikeLang(String yikeLang) {
        this.yikeLang = yikeLang;
        return this;
    }
    public String getYikeLang() {
        return this.yikeLang;
    }

}
