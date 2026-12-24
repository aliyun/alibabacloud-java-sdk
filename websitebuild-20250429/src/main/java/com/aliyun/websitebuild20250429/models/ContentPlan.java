// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class ContentPlan extends TeaModel {
    @NameInMap("AdditionalRequirements")
    public String additionalRequirements;

    @NameInMap("AnalysisTaskId")
    public String analysisTaskId;

    @NameInMap("ConfigRevision")
    public Long configRevision;

    /**
     * <strong>example:</strong>
     * <p>BOTH</p>
     */
    @NameInMap("DeliveryMode")
    public String deliveryMode;

    @NameInMap("DiagnosisCompletedAt")
    public Long diagnosisCompletedAt;

    @NameInMap("DiagnosisTaskId")
    public String diagnosisTaskId;

    @NameInMap("DiagnosisType")
    public String diagnosisType;

    @NameInMap("EndDate")
    public String endDate;

    @NameInMap("GenerationTaskId")
    public String generationTaskId;

    @NameInMap("PlanId")
    public String planId;

    @NameInMap("ProjectId")
    public String projectId;

    @NameInMap("PublishFrequency")
    public Integer publishFrequency;

    @NameInMap("ReportConfigRevision")
    public Long reportConfigRevision;

    @NameInMap("StartDate")
    public String startDate;

    @NameInMap("Status")
    public String status;

    @NameInMap("Summary")
    public String summary;

    @NameInMap("SupersededBy")
    public String supersededBy;

    @NameInMap("Timezone")
    public String timezone;

    /**
     * <strong>example:</strong>
     * <p>WS20261126000000000001</p>
     */
    @NameInMap("WebsiteId")
    public String websiteId;

    @NameInMap("Weekdays")
    public java.util.List<Integer> weekdays;

    public static ContentPlan build(java.util.Map<String, ?> map) throws Exception {
        ContentPlan self = new ContentPlan();
        return TeaModel.build(map, self);
    }

    public ContentPlan setAdditionalRequirements(String additionalRequirements) {
        this.additionalRequirements = additionalRequirements;
        return this;
    }
    public String getAdditionalRequirements() {
        return this.additionalRequirements;
    }

    public ContentPlan setAnalysisTaskId(String analysisTaskId) {
        this.analysisTaskId = analysisTaskId;
        return this;
    }
    public String getAnalysisTaskId() {
        return this.analysisTaskId;
    }

    public ContentPlan setConfigRevision(Long configRevision) {
        this.configRevision = configRevision;
        return this;
    }
    public Long getConfigRevision() {
        return this.configRevision;
    }

    public ContentPlan setDeliveryMode(String deliveryMode) {
        this.deliveryMode = deliveryMode;
        return this;
    }
    public String getDeliveryMode() {
        return this.deliveryMode;
    }

    public ContentPlan setDiagnosisCompletedAt(Long diagnosisCompletedAt) {
        this.diagnosisCompletedAt = diagnosisCompletedAt;
        return this;
    }
    public Long getDiagnosisCompletedAt() {
        return this.diagnosisCompletedAt;
    }

    public ContentPlan setDiagnosisTaskId(String diagnosisTaskId) {
        this.diagnosisTaskId = diagnosisTaskId;
        return this;
    }
    public String getDiagnosisTaskId() {
        return this.diagnosisTaskId;
    }

    public ContentPlan setDiagnosisType(String diagnosisType) {
        this.diagnosisType = diagnosisType;
        return this;
    }
    public String getDiagnosisType() {
        return this.diagnosisType;
    }

    public ContentPlan setEndDate(String endDate) {
        this.endDate = endDate;
        return this;
    }
    public String getEndDate() {
        return this.endDate;
    }

    public ContentPlan setGenerationTaskId(String generationTaskId) {
        this.generationTaskId = generationTaskId;
        return this;
    }
    public String getGenerationTaskId() {
        return this.generationTaskId;
    }

    public ContentPlan setPlanId(String planId) {
        this.planId = planId;
        return this;
    }
    public String getPlanId() {
        return this.planId;
    }

    public ContentPlan setProjectId(String projectId) {
        this.projectId = projectId;
        return this;
    }
    public String getProjectId() {
        return this.projectId;
    }

    public ContentPlan setPublishFrequency(Integer publishFrequency) {
        this.publishFrequency = publishFrequency;
        return this;
    }
    public Integer getPublishFrequency() {
        return this.publishFrequency;
    }

    public ContentPlan setReportConfigRevision(Long reportConfigRevision) {
        this.reportConfigRevision = reportConfigRevision;
        return this;
    }
    public Long getReportConfigRevision() {
        return this.reportConfigRevision;
    }

    public ContentPlan setStartDate(String startDate) {
        this.startDate = startDate;
        return this;
    }
    public String getStartDate() {
        return this.startDate;
    }

    public ContentPlan setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ContentPlan setSummary(String summary) {
        this.summary = summary;
        return this;
    }
    public String getSummary() {
        return this.summary;
    }

    public ContentPlan setSupersededBy(String supersededBy) {
        this.supersededBy = supersededBy;
        return this;
    }
    public String getSupersededBy() {
        return this.supersededBy;
    }

    public ContentPlan setTimezone(String timezone) {
        this.timezone = timezone;
        return this;
    }
    public String getTimezone() {
        return this.timezone;
    }

    public ContentPlan setWebsiteId(String websiteId) {
        this.websiteId = websiteId;
        return this;
    }
    public String getWebsiteId() {
        return this.websiteId;
    }

    public ContentPlan setWeekdays(java.util.List<Integer> weekdays) {
        this.weekdays = weekdays;
        return this;
    }
    public java.util.List<Integer> getWeekdays() {
        return this.weekdays;
    }

}
