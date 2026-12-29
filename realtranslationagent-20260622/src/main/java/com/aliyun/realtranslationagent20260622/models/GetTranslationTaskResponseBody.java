// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.realtranslationagent20260622.models;

import com.aliyun.tea.*;

public class GetTranslationTaskResponseBody extends TeaModel {
    /**
     * <p>The response code.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The business data.</p>
     */
    @NameInMap("Data")
    public GetTranslationTaskResponseBodyData data;

    /**
     * <p>The response message.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>EDD51FD8-93E0-5161-BCA6-38A8393F26D9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetTranslationTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetTranslationTaskResponseBody self = new GetTranslationTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public GetTranslationTaskResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetTranslationTaskResponseBody setData(GetTranslationTaskResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetTranslationTaskResponseBodyData getData() {
        return this.data;
    }

    public GetTranslationTaskResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetTranslationTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetTranslationTaskResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetTranslationTaskResponseBodyDataConfigVideoOutput extends TeaModel {
        /**
         * <p>The number of custom subtitle cues. This parameter is returned only when custom subtitles are enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("CustomSubtitleCueCount")
        public Integer customSubtitleCueCount;

        /**
         * <p>Specifies whether custom subtitles are used.</p>
         */
        @NameInMap("CustomSubtitleEnabled")
        public Boolean customSubtitleEnabled;

        /**
         * <p>Specifies whether to generate dubbing in the target language.</p>
         */
        @NameInMap("DubbingEnabled")
        public Boolean dubbingEnabled;

        /**
         * <p>Specifies whether lip sync is enabled for the current task.</p>
         */
        @NameInMap("LipSyncEnabled")
        public Boolean lipSyncEnabled;

        /**
         * <p>Specifies whether to erase the original subtitles in the video.</p>
         */
        @NameInMap("SourceSubtitleErased")
        public Boolean sourceSubtitleErased;

        /**
         * <p>Specifies whether to display only the translated text or bilingual subtitles.</p>
         * 
         * <strong>example:</strong>
         * <p>TARGET</p>
         */
        @NameInMap("SubtitleContent")
        public String subtitleContent;

        /**
         * <p>Specifies whether to display subtitles on the screen.</p>
         */
        @NameInMap("SubtitleEnabled")
        public Boolean subtitleEnabled;

        /**
         * <p>Specifies whether to deliver additional SRT and ASS subtitle files.</p>
         */
        @NameInMap("SubtitleFileEnabled")
        public Boolean subtitleFileEnabled;

        /**
         * <p>The position of the subtitles.</p>
         * 
         * <strong>example:</strong>
         * <p>BOTTOM</p>
         */
        @NameInMap("SubtitlePosition")
        public String subtitlePosition;

        public static GetTranslationTaskResponseBodyDataConfigVideoOutput build(java.util.Map<String, ?> map) throws Exception {
            GetTranslationTaskResponseBodyDataConfigVideoOutput self = new GetTranslationTaskResponseBodyDataConfigVideoOutput();
            return TeaModel.build(map, self);
        }

        public GetTranslationTaskResponseBodyDataConfigVideoOutput setCustomSubtitleCueCount(Integer customSubtitleCueCount) {
            this.customSubtitleCueCount = customSubtitleCueCount;
            return this;
        }
        public Integer getCustomSubtitleCueCount() {
            return this.customSubtitleCueCount;
        }

        public GetTranslationTaskResponseBodyDataConfigVideoOutput setCustomSubtitleEnabled(Boolean customSubtitleEnabled) {
            this.customSubtitleEnabled = customSubtitleEnabled;
            return this;
        }
        public Boolean getCustomSubtitleEnabled() {
            return this.customSubtitleEnabled;
        }

        public GetTranslationTaskResponseBodyDataConfigVideoOutput setDubbingEnabled(Boolean dubbingEnabled) {
            this.dubbingEnabled = dubbingEnabled;
            return this;
        }
        public Boolean getDubbingEnabled() {
            return this.dubbingEnabled;
        }

        public GetTranslationTaskResponseBodyDataConfigVideoOutput setLipSyncEnabled(Boolean lipSyncEnabled) {
            this.lipSyncEnabled = lipSyncEnabled;
            return this;
        }
        public Boolean getLipSyncEnabled() {
            return this.lipSyncEnabled;
        }

        public GetTranslationTaskResponseBodyDataConfigVideoOutput setSourceSubtitleErased(Boolean sourceSubtitleErased) {
            this.sourceSubtitleErased = sourceSubtitleErased;
            return this;
        }
        public Boolean getSourceSubtitleErased() {
            return this.sourceSubtitleErased;
        }

        public GetTranslationTaskResponseBodyDataConfigVideoOutput setSubtitleContent(String subtitleContent) {
            this.subtitleContent = subtitleContent;
            return this;
        }
        public String getSubtitleContent() {
            return this.subtitleContent;
        }

        public GetTranslationTaskResponseBodyDataConfigVideoOutput setSubtitleEnabled(Boolean subtitleEnabled) {
            this.subtitleEnabled = subtitleEnabled;
            return this;
        }
        public Boolean getSubtitleEnabled() {
            return this.subtitleEnabled;
        }

        public GetTranslationTaskResponseBodyDataConfigVideoOutput setSubtitleFileEnabled(Boolean subtitleFileEnabled) {
            this.subtitleFileEnabled = subtitleFileEnabled;
            return this;
        }
        public Boolean getSubtitleFileEnabled() {
            return this.subtitleFileEnabled;
        }

        public GetTranslationTaskResponseBodyDataConfigVideoOutput setSubtitlePosition(String subtitlePosition) {
            this.subtitlePosition = subtitlePosition;
            return this;
        }
        public String getSubtitlePosition() {
            return this.subtitlePosition;
        }

    }

    public static class GetTranslationTaskResponseBodyDataConfig extends TeaModel {
        /**
         * <p>The confidentiality level. Valid values:</p>
         * <ul>
         * <li>public: Standard confidentiality.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>public</p>
         */
        @NameInMap("SecurityLevel")
        public String securityLevel;

        /**
         * <p>The source language of the file.</p>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        @NameInMap("SourceLanguage")
        public String sourceLanguage;

        /**
         * <p>The translation style. This parameter takes effect only when the translated file is a PPT file. Valid values:</p>
         * <ul>
         * <li>normal: Standard. The original information is fully preserved.</li>
         * <li>minimal: Concise. The information is more concise and the layout is more visually appealing.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>minimal</p>
         */
        @NameInMap("Style")
        public String style;

        /**
         * <p>The target language.</p>
         * 
         * <strong>example:</strong>
         * <p>en</p>
         */
        @NameInMap("TargetLanguage")
        public String targetLanguage;

        /**
         * <p>The translation template. Valid values:</p>
         * <ul>
         * <li>common: General.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>common</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The video subtitle and dubbing options. This parameter takes effect only for video tasks.</p>
         */
        @NameInMap("VideoOutput")
        public GetTranslationTaskResponseBodyDataConfigVideoOutput videoOutput;

        public static GetTranslationTaskResponseBodyDataConfig build(java.util.Map<String, ?> map) throws Exception {
            GetTranslationTaskResponseBodyDataConfig self = new GetTranslationTaskResponseBodyDataConfig();
            return TeaModel.build(map, self);
        }

        public GetTranslationTaskResponseBodyDataConfig setSecurityLevel(String securityLevel) {
            this.securityLevel = securityLevel;
            return this;
        }
        public String getSecurityLevel() {
            return this.securityLevel;
        }

        public GetTranslationTaskResponseBodyDataConfig setSourceLanguage(String sourceLanguage) {
            this.sourceLanguage = sourceLanguage;
            return this;
        }
        public String getSourceLanguage() {
            return this.sourceLanguage;
        }

        public GetTranslationTaskResponseBodyDataConfig setStyle(String style) {
            this.style = style;
            return this;
        }
        public String getStyle() {
            return this.style;
        }

        public GetTranslationTaskResponseBodyDataConfig setTargetLanguage(String targetLanguage) {
            this.targetLanguage = targetLanguage;
            return this;
        }
        public String getTargetLanguage() {
            return this.targetLanguage;
        }

        public GetTranslationTaskResponseBodyDataConfig setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public GetTranslationTaskResponseBodyDataConfig setVideoOutput(GetTranslationTaskResponseBodyDataConfigVideoOutput videoOutput) {
            this.videoOutput = videoOutput;
            return this;
        }
        public GetTranslationTaskResponseBodyDataConfigVideoOutput getVideoOutput() {
            return this.videoOutput;
        }

    }

    public static class GetTranslationTaskResponseBodyDataExtractedTerms extends TeaModel {
        /**
         * <p>The source term.</p>
         * 
         * <strong>example:</strong>
         * <p>Puppy</p>
         */
        @NameInMap("SourceTerm")
        public String sourceTerm;

        /**
         * <p>The target term.</p>
         * 
         * <strong>example:</strong>
         * <p>dog</p>
         */
        @NameInMap("TargetTerm")
        public String targetTerm;

        public static GetTranslationTaskResponseBodyDataExtractedTerms build(java.util.Map<String, ?> map) throws Exception {
            GetTranslationTaskResponseBodyDataExtractedTerms self = new GetTranslationTaskResponseBodyDataExtractedTerms();
            return TeaModel.build(map, self);
        }

        public GetTranslationTaskResponseBodyDataExtractedTerms setSourceTerm(String sourceTerm) {
            this.sourceTerm = sourceTerm;
            return this;
        }
        public String getSourceTerm() {
            return this.sourceTerm;
        }

        public GetTranslationTaskResponseBodyDataExtractedTerms setTargetTerm(String targetTerm) {
            this.targetTerm = targetTerm;
            return this;
        }
        public String getTargetTerm() {
            return this.targetTerm;
        }

    }

    public static class GetTranslationTaskResponseBodyData extends TeaModel {
        /**
         * <p>The request ID of the agent platform for document body translation. This value is empty if not obtained. It is different from the RequestId of the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>mq-408cc8807278e81cdfab3940af825d03ecc33aa2d9d35d95f57bac406587</p>
         */
        @NameInMap("AgentRequestId")
        public String agentRequestId;

        /**
         * <p>The session ID of the agent used for document body translation. This value is empty if not obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>word-62199-1797410206185</p>
         */
        @NameInMap("AgentSessionId")
        public String agentSessionId;

        /**
         * <p>The trace ID of the agent platform for document body translation. This value is empty if not obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>cc8e9885-a08c-393a-b9cf-eea9a37a0f74</p>
         */
        @NameInMap("AgentTraceId")
        public String agentTraceId;

        /**
         * <p>The ID of the previously submitted translation task. This parameter is passed when a translation task is resubmitted.</p>
         * 
         * <strong>example:</strong>
         * <p>f9c35b0453b</p>
         */
        @NameInMap("BaseTaskId")
        public String baseTaskId;

        /**
         * <p>The translation configuration.</p>
         */
        @NameInMap("Config")
        public GetTranslationTaskResponseBodyDataConfig config;

        /**
         * <p>The number of credits consumed by the current task.</p>
         * 
         * <strong>example:</strong>
         * <p>2.5510</p>
         */
        @NameInMap("CostCredits")
        public Double costCredits;

        /**
         * <p>The time consumed in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>43</p>
         */
        @NameInMap("CostTime")
        public Long costTime;

        /**
         * <p>Specifies whether the credits for the task have been confirmed and deducted.</p>
         */
        @NameInMap("CreditsDeducted")
        public Boolean creditsDeducted;

        /**
         * <p>The error message when the task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>error</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The estimated number of credits to be consumed.</p>
         * 
         * <strong>example:</strong>
         * <p>2.5510</p>
         */
        @NameInMap("EstimatedCostCredits")
        public Double estimatedCostCredits;

        /**
         * <p>The estimated translation time in <strong>seconds</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>40000</p>
         */
        @NameInMap("EstimatedTime")
        public Long estimatedTime;

        /**
         * <p>The terms used in the current task.</p>
         */
        @NameInMap("ExtractedTerms")
        public java.util.List<GetTranslationTaskResponseBodyDataExtractedTerms> extractedTerms;

        /**
         * <p>The failure code. This parameter has a value only when the task is blocked due to no human voice detected. The value is VIDEO_NO_SPEECH.</p>
         * 
         * <strong>example:</strong>
         * <p>VIDEO_NO_SPEECH</p>
         */
        @NameInMap("FailureCode")
        public String failureCode;

        /**
         * <p>The parsed file format.</p>
         * 
         * <strong>example:</strong>
         * <p>PPTX</p>
         */
        @NameInMap("FileFormat")
        public String fileFormat;

        /**
         * <p>The file name.</p>
         * 
         * <strong>example:</strong>
         * <p>translated_a_file.pptx</p>
         */
        @NameInMap("FileName")
        public String fileName;

        /**
         * <p>The task completion time. The value is a 13-digit timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1774147442</p>
         */
        @NameInMap("FinishedAt")
        public String finishedAt;

        /**
         * <p>The languages that support font modification and their corresponding font lists. The key of the map indicates the language. Currently supported languages include English, French, Indonesian, and Japanese.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;default&quot;: [
         *         &quot;Arial&quot;,
         *         &quot;Calibri&quot;,
         *         &quot;Times New Roman&quot;
         *     ],
         *     &quot;ja&quot;: [
         *         &quot;MS Mincho&quot;,
         *         &quot;Yu Mincho&quot;,
         *         &quot;Meiryo&quot;
         *     ],
         *     &quot;en&quot;: [
         *         &quot;Times New Roman&quot;,
         *         &quot;Calibri&quot;,
         *         &quot;Arial&quot;
         *     ],
         *     &quot;id&quot;: [
         *         &quot;Arial&quot;,
         *         &quot;Calibri&quot;,
         *         &quot;Times New Roman&quot;
         *     ],
         *     &quot;fr&quot;: [
         *         &quot;Calibri&quot;,
         *         &quot;Arial&quot;,
         *         &quot;Marianne&quot;
         *     ]
         * }</p>
         */
        @NameInMap("Fonts")
        public java.util.Map<String, java.util.List<String>> fonts;

        /**
         * <p>Specifies whether a full preview of the translated text is allowed. In scenarios such as free retranslation, a full preview is allowed even if no fees have been deducted.</p>
         */
        @NameInMap("FullPreviewAllowed")
        public Boolean fullPreviewAllowed;

        /**
         * <p>The ID of the organization.</p>
         * 
         * <strong>example:</strong>
         * <p>org_e5b74*****9c94209</p>
         */
        @NameInMap("OrgId")
        public String orgId;

        /**
         * <p>The source file URL.</p>
         * 
         * <strong>example:</strong>
         * <p>translated_a_file.pptx</p>
         */
        @NameInMap("OriginalFileName")
        public String originalFileName;

        /**
         * <p>The page count of the uploaded file.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("PageCount")
        public Long pageCount;

        /**
         * <p>The progress percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>90</p>
         */
        @NameInMap("Progress")
        public Integer progress;

        /**
         * <p>The task status.</p>
         * 
         * <strong>example:</strong>
         * <p>PROCESSING</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The ID of the translation task.</p>
         * 
         * <strong>example:</strong>
         * <p>f9c35b0453b</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        /**
         * <p>The task type. Valid values:</p>
         * <ul>
         * <li>DOCUMENT: Document.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DOCUMENT</p>
         */
        @NameInMap("TaskType")
        public String taskType;

        /**
         * <p>The word count of the uploaded document.</p>
         * 
         * <strong>example:</strong>
         * <p>1600</p>
         */
        @NameInMap("WordCount")
        public Long wordCount;

        /**
         * <p>The ID of the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>c2b898f******c985c</p>
         */
        @NameInMap("WorkSpaceId")
        public String workSpaceId;

        public static GetTranslationTaskResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetTranslationTaskResponseBodyData self = new GetTranslationTaskResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetTranslationTaskResponseBodyData setAgentRequestId(String agentRequestId) {
            this.agentRequestId = agentRequestId;
            return this;
        }
        public String getAgentRequestId() {
            return this.agentRequestId;
        }

        public GetTranslationTaskResponseBodyData setAgentSessionId(String agentSessionId) {
            this.agentSessionId = agentSessionId;
            return this;
        }
        public String getAgentSessionId() {
            return this.agentSessionId;
        }

        public GetTranslationTaskResponseBodyData setAgentTraceId(String agentTraceId) {
            this.agentTraceId = agentTraceId;
            return this;
        }
        public String getAgentTraceId() {
            return this.agentTraceId;
        }

        public GetTranslationTaskResponseBodyData setBaseTaskId(String baseTaskId) {
            this.baseTaskId = baseTaskId;
            return this;
        }
        public String getBaseTaskId() {
            return this.baseTaskId;
        }

        public GetTranslationTaskResponseBodyData setConfig(GetTranslationTaskResponseBodyDataConfig config) {
            this.config = config;
            return this;
        }
        public GetTranslationTaskResponseBodyDataConfig getConfig() {
            return this.config;
        }

        public GetTranslationTaskResponseBodyData setCostCredits(Double costCredits) {
            this.costCredits = costCredits;
            return this;
        }
        public Double getCostCredits() {
            return this.costCredits;
        }

        public GetTranslationTaskResponseBodyData setCostTime(Long costTime) {
            this.costTime = costTime;
            return this;
        }
        public Long getCostTime() {
            return this.costTime;
        }

        public GetTranslationTaskResponseBodyData setCreditsDeducted(Boolean creditsDeducted) {
            this.creditsDeducted = creditsDeducted;
            return this;
        }
        public Boolean getCreditsDeducted() {
            return this.creditsDeducted;
        }

        public GetTranslationTaskResponseBodyData setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public GetTranslationTaskResponseBodyData setEstimatedCostCredits(Double estimatedCostCredits) {
            this.estimatedCostCredits = estimatedCostCredits;
            return this;
        }
        public Double getEstimatedCostCredits() {
            return this.estimatedCostCredits;
        }

        public GetTranslationTaskResponseBodyData setEstimatedTime(Long estimatedTime) {
            this.estimatedTime = estimatedTime;
            return this;
        }
        public Long getEstimatedTime() {
            return this.estimatedTime;
        }

        public GetTranslationTaskResponseBodyData setExtractedTerms(java.util.List<GetTranslationTaskResponseBodyDataExtractedTerms> extractedTerms) {
            this.extractedTerms = extractedTerms;
            return this;
        }
        public java.util.List<GetTranslationTaskResponseBodyDataExtractedTerms> getExtractedTerms() {
            return this.extractedTerms;
        }

        public GetTranslationTaskResponseBodyData setFailureCode(String failureCode) {
            this.failureCode = failureCode;
            return this;
        }
        public String getFailureCode() {
            return this.failureCode;
        }

        public GetTranslationTaskResponseBodyData setFileFormat(String fileFormat) {
            this.fileFormat = fileFormat;
            return this;
        }
        public String getFileFormat() {
            return this.fileFormat;
        }

        public GetTranslationTaskResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public GetTranslationTaskResponseBodyData setFinishedAt(String finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }
        public String getFinishedAt() {
            return this.finishedAt;
        }

        public GetTranslationTaskResponseBodyData setFonts(java.util.Map<String, java.util.List<String>> fonts) {
            this.fonts = fonts;
            return this;
        }
        public java.util.Map<String, java.util.List<String>> getFonts() {
            return this.fonts;
        }

        public GetTranslationTaskResponseBodyData setFullPreviewAllowed(Boolean fullPreviewAllowed) {
            this.fullPreviewAllowed = fullPreviewAllowed;
            return this;
        }
        public Boolean getFullPreviewAllowed() {
            return this.fullPreviewAllowed;
        }

        public GetTranslationTaskResponseBodyData setOrgId(String orgId) {
            this.orgId = orgId;
            return this;
        }
        public String getOrgId() {
            return this.orgId;
        }

        public GetTranslationTaskResponseBodyData setOriginalFileName(String originalFileName) {
            this.originalFileName = originalFileName;
            return this;
        }
        public String getOriginalFileName() {
            return this.originalFileName;
        }

        public GetTranslationTaskResponseBodyData setPageCount(Long pageCount) {
            this.pageCount = pageCount;
            return this;
        }
        public Long getPageCount() {
            return this.pageCount;
        }

        public GetTranslationTaskResponseBodyData setProgress(Integer progress) {
            this.progress = progress;
            return this;
        }
        public Integer getProgress() {
            return this.progress;
        }

        public GetTranslationTaskResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetTranslationTaskResponseBodyData setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public GetTranslationTaskResponseBodyData setTaskType(String taskType) {
            this.taskType = taskType;
            return this;
        }
        public String getTaskType() {
            return this.taskType;
        }

        public GetTranslationTaskResponseBodyData setWordCount(Long wordCount) {
            this.wordCount = wordCount;
            return this;
        }
        public Long getWordCount() {
            return this.wordCount;
        }

        public GetTranslationTaskResponseBodyData setWorkSpaceId(String workSpaceId) {
            this.workSpaceId = workSpaceId;
            return this;
        }
        public String getWorkSpaceId() {
            return this.workSpaceId;
        }

    }

}
