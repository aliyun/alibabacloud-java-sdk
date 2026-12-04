// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListTopJobInfoRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("endTime")
    public Long endTime;

    @NameInMap("jobInfoType")
    public String jobInfoType;

    @NameInMap("projectList")
    public java.util.List<String> projectList;

    @NameInMap("quotaNicknameList")
    public java.util.List<String> quotaNicknameList;

    @NameInMap("region")
    public String region;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("startTime")
    public Long startTime;

    @NameInMap("tenantId")
    public String tenantId;

    @NameInMap("topN")
    public Integer topN;

    @NameInMap("type")
    public String type;

    public static ListTopJobInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        ListTopJobInfoRequest self = new ListTopJobInfoRequest();
        return TeaModel.build(map, self);
    }

    public ListTopJobInfoRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public ListTopJobInfoRequest setJobInfoType(String jobInfoType) {
        this.jobInfoType = jobInfoType;
        return this;
    }
    public String getJobInfoType() {
        return this.jobInfoType;
    }

    public ListTopJobInfoRequest setProjectList(java.util.List<String> projectList) {
        this.projectList = projectList;
        return this;
    }
    public java.util.List<String> getProjectList() {
        return this.projectList;
    }

    public ListTopJobInfoRequest setQuotaNicknameList(java.util.List<String> quotaNicknameList) {
        this.quotaNicknameList = quotaNicknameList;
        return this;
    }
    public java.util.List<String> getQuotaNicknameList() {
        return this.quotaNicknameList;
    }

    public ListTopJobInfoRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public ListTopJobInfoRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public ListTopJobInfoRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

    public ListTopJobInfoRequest setTopN(Integer topN) {
        this.topN = topN;
        return this;
    }
    public Integer getTopN() {
        return this.topN;
    }

    public ListTopJobInfoRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
