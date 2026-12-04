// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetRunningJobsRequest extends TeaModel {
    /**
     * <p>The start time of the query. This time refers to the submission time of the job.</p>
     * <ul>
     * <li>The time range defined by the <strong>from</strong> and <strong>to</strong> request parameters is a closed interval, which means it includes both the start time and the end time. If the values of <strong>from</strong> and <strong>to</strong> are the same, the interval is invalid and the function returns an empty result.</li>
     * <li>The value is a UNIX timestamp that represents the number of seconds that have elapsed since 00:00:00 UTC on January 1, 1970.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1683785928</p>
     */
    @NameInMap("from")
    public Long from;

    /**
     * <p>The list of job executors.</p>
     */
    @NameInMap("jobOwnerList")
    public java.util.List<String> jobOwnerList;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Long pageNumber;

    /**
     * <p>The number of entries to return on each page. Default value: 10. Maximum value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>The list of quota nicknames used by the jobs.</p>
     */
    @NameInMap("quotaNicknameList")
    public java.util.List<String> quotaNicknameList;

    /**
     * <p>The end time of the query. This time refers to the submission time of the job.</p>
     * <ul>
     * <li>The time range defined by the <strong>from</strong> and <strong>to</strong> request parameters is a closed interval, which means it includes both the start time and the end time. If the values of <strong>from</strong> and <strong>to</strong> are the same, the interval is invalid and the function returns an empty result.</li>
     * <li>The value is a UNIX timestamp that represents the number of seconds that have elapsed since 00:00:00 UTC on January 1, 1970.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1683612946</p>
     */
    @NameInMap("to")
    public Long to;

    public static GetRunningJobsRequest build(java.util.Map<String, ?> map) throws Exception {
        GetRunningJobsRequest self = new GetRunningJobsRequest();
        return TeaModel.build(map, self);
    }

    public GetRunningJobsRequest setFrom(Long from) {
        this.from = from;
        return this;
    }
    public Long getFrom() {
        return this.from;
    }

    public GetRunningJobsRequest setJobOwnerList(java.util.List<String> jobOwnerList) {
        this.jobOwnerList = jobOwnerList;
        return this;
    }
    public java.util.List<String> getJobOwnerList() {
        return this.jobOwnerList;
    }

    public GetRunningJobsRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public GetRunningJobsRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public GetRunningJobsRequest setQuotaNicknameList(java.util.List<String> quotaNicknameList) {
        this.quotaNicknameList = quotaNicknameList;
        return this;
    }
    public java.util.List<String> getQuotaNicknameList() {
        return this.quotaNicknameList;
    }

    public GetRunningJobsRequest setTo(Long to) {
        this.to = to;
        return this;
    }
    public Long getTo() {
        return this.to;
    }

}
