// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListTopJobInfoShrinkRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("endTime")
    public Long endTime;

    @NameInMap("jobInfoType")
    public String jobInfoType;

    @NameInMap("projectList")
    public String projectListShrink;

    @NameInMap("quotaNicknameList")
    public String quotaNicknameListShrink;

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

    public static ListTopJobInfoShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListTopJobInfoShrinkRequest self = new ListTopJobInfoShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListTopJobInfoShrinkRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public ListTopJobInfoShrinkRequest setJobInfoType(String jobInfoType) {
        this.jobInfoType = jobInfoType;
        return this;
    }
    public String getJobInfoType() {
        return this.jobInfoType;
    }

    public ListTopJobInfoShrinkRequest setProjectListShrink(String projectListShrink) {
        this.projectListShrink = projectListShrink;
        return this;
    }
    public String getProjectListShrink() {
        return this.projectListShrink;
    }

    public ListTopJobInfoShrinkRequest setQuotaNicknameListShrink(String quotaNicknameListShrink) {
        this.quotaNicknameListShrink = quotaNicknameListShrink;
        return this;
    }
    public String getQuotaNicknameListShrink() {
        return this.quotaNicknameListShrink;
    }

    public ListTopJobInfoShrinkRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public ListTopJobInfoShrinkRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public ListTopJobInfoShrinkRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

    public ListTopJobInfoShrinkRequest setTopN(Integer topN) {
        this.topN = topN;
        return this;
    }
    public Integer getTopN() {
        return this.topN;
    }

    public ListTopJobInfoShrinkRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
