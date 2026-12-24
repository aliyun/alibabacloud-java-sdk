// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class ContentPlanGenerationTask extends TeaModel {
    @NameInMap("Analysis")
    public ContentPlanGenerationTaskAnalysis analysis;

    @NameInMap("AnalysisTaskId")
    public String analysisTaskId;

    @NameInMap("ConfigRevision")
    public Long configRevision;

    @NameInMap("DiagnosisTaskId")
    public String diagnosisTaskId;

    @NameInMap("ErrorCode")
    public String errorCode;

    @NameInMap("ErrorMessage")
    public String errorMessage;

    @NameInMap("PlanId")
    public String planId;

    @NameInMap("Progress")
    public Integer progress;

    @NameInMap("ProjectId")
    public String projectId;

    @NameInMap("ReportConfigRevision")
    public Long reportConfigRevision;

    @NameInMap("StaleConfig")
    public Boolean staleConfig;

    @NameInMap("Status")
    public String status;

    @NameInMap("SubmittedAt")
    public Long submittedAt;

    @NameInMap("TaskId")
    public String taskId;

    @NameInMap("TaskType")
    public String taskType;

    @NameInMap("UpdatedAt")
    public Long updatedAt;

    public static ContentPlanGenerationTask build(java.util.Map<String, ?> map) throws Exception {
        ContentPlanGenerationTask self = new ContentPlanGenerationTask();
        return TeaModel.build(map, self);
    }

    public ContentPlanGenerationTask setAnalysis(ContentPlanGenerationTaskAnalysis analysis) {
        this.analysis = analysis;
        return this;
    }
    public ContentPlanGenerationTaskAnalysis getAnalysis() {
        return this.analysis;
    }

    public ContentPlanGenerationTask setAnalysisTaskId(String analysisTaskId) {
        this.analysisTaskId = analysisTaskId;
        return this;
    }
    public String getAnalysisTaskId() {
        return this.analysisTaskId;
    }

    public ContentPlanGenerationTask setConfigRevision(Long configRevision) {
        this.configRevision = configRevision;
        return this;
    }
    public Long getConfigRevision() {
        return this.configRevision;
    }

    public ContentPlanGenerationTask setDiagnosisTaskId(String diagnosisTaskId) {
        this.diagnosisTaskId = diagnosisTaskId;
        return this;
    }
    public String getDiagnosisTaskId() {
        return this.diagnosisTaskId;
    }

    public ContentPlanGenerationTask setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ContentPlanGenerationTask setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public ContentPlanGenerationTask setPlanId(String planId) {
        this.planId = planId;
        return this;
    }
    public String getPlanId() {
        return this.planId;
    }

    public ContentPlanGenerationTask setProgress(Integer progress) {
        this.progress = progress;
        return this;
    }
    public Integer getProgress() {
        return this.progress;
    }

    public ContentPlanGenerationTask setProjectId(String projectId) {
        this.projectId = projectId;
        return this;
    }
    public String getProjectId() {
        return this.projectId;
    }

    public ContentPlanGenerationTask setReportConfigRevision(Long reportConfigRevision) {
        this.reportConfigRevision = reportConfigRevision;
        return this;
    }
    public Long getReportConfigRevision() {
        return this.reportConfigRevision;
    }

    public ContentPlanGenerationTask setStaleConfig(Boolean staleConfig) {
        this.staleConfig = staleConfig;
        return this;
    }
    public Boolean getStaleConfig() {
        return this.staleConfig;
    }

    public ContentPlanGenerationTask setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ContentPlanGenerationTask setSubmittedAt(Long submittedAt) {
        this.submittedAt = submittedAt;
        return this;
    }
    public Long getSubmittedAt() {
        return this.submittedAt;
    }

    public ContentPlanGenerationTask setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public ContentPlanGenerationTask setTaskType(String taskType) {
        this.taskType = taskType;
        return this;
    }
    public String getTaskType() {
        return this.taskType;
    }

    public ContentPlanGenerationTask setUpdatedAt(Long updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public Long getUpdatedAt() {
        return this.updatedAt;
    }

    public static class ContentPlanGenerationTaskAnalysisModules extends TeaModel {
        @NameInMap("Content")
        public String content;

        @NameInMap("KeyQuestions")
        public java.util.List<String> keyQuestions;

        @NameInMap("Title")
        public String title;

        public static ContentPlanGenerationTaskAnalysisModules build(java.util.Map<String, ?> map) throws Exception {
            ContentPlanGenerationTaskAnalysisModules self = new ContentPlanGenerationTaskAnalysisModules();
            return TeaModel.build(map, self);
        }

        public ContentPlanGenerationTaskAnalysisModules setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public ContentPlanGenerationTaskAnalysisModules setKeyQuestions(java.util.List<String> keyQuestions) {
            this.keyQuestions = keyQuestions;
            return this;
        }
        public java.util.List<String> getKeyQuestions() {
            return this.keyQuestions;
        }

        public ContentPlanGenerationTaskAnalysisModules setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class ContentPlanGenerationTaskAnalysis extends TeaModel {
        @NameInMap("Modules")
        public java.util.List<ContentPlanGenerationTaskAnalysisModules> modules;

        @NameInMap("ReferenceWritingNotes")
        public java.util.List<String> referenceWritingNotes;

        @NameInMap("Summary")
        public String summary;

        public static ContentPlanGenerationTaskAnalysis build(java.util.Map<String, ?> map) throws Exception {
            ContentPlanGenerationTaskAnalysis self = new ContentPlanGenerationTaskAnalysis();
            return TeaModel.build(map, self);
        }

        public ContentPlanGenerationTaskAnalysis setModules(java.util.List<ContentPlanGenerationTaskAnalysisModules> modules) {
            this.modules = modules;
            return this;
        }
        public java.util.List<ContentPlanGenerationTaskAnalysisModules> getModules() {
            return this.modules;
        }

        public ContentPlanGenerationTaskAnalysis setReferenceWritingNotes(java.util.List<String> referenceWritingNotes) {
            this.referenceWritingNotes = referenceWritingNotes;
            return this;
        }
        public java.util.List<String> getReferenceWritingNotes() {
            return this.referenceWritingNotes;
        }

        public ContentPlanGenerationTaskAnalysis setSummary(String summary) {
            this.summary = summary;
            return this;
        }
        public String getSummary() {
            return this.summary;
        }

    }

}
