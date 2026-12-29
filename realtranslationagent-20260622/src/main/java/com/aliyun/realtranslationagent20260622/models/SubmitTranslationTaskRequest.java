// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.realtranslationagent20260622.models;

import com.aliyun.tea.*;

public class SubmitTranslationTaskRequest extends TeaModel {
    /**
     * <p>The API key that represents the identity of member accounts. You can obtain the API key from the Machine Translation console.</p>
     * 
     * <strong>example:</strong>
     * <p>sk-0123456789ab****0123456789abcdef</p>
     */
    @NameInMap("APIKey")
    public String APIKey;

    /**
     * <p>The ID of a previously submitted translation task. Pass this parameter when you resubmit a translation task.</p>
     * <ul>
     * <li>You must specify either this parameter or TaskId.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>f9c35b0453b</p>
     */
    @NameInMap("BaseTaskId")
    public String baseTaskId;

    /**
     * <p>The translation configuration.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *         &quot;SourceLanguage&quot;: &quot;zh&quot;,
     *         &quot;TargetLanguage&quot;: &quot;en&quot;,
     *         &quot;Style&quot;: &quot;minimal&quot;,
     *         &quot;Font&quot;: &quot;Arial&quot;
     *     }</p>
     */
    @NameInMap("Config")
    public SubmitTranslationTaskRequestConfig config;

    /**
     * <p>The custom terms.</p>
     * <blockquote>
     * <p>Notice: Custom terms are for reference only. The actual translation results may vary. The final output shall prevail.</notice></p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;SourceTerm&quot;:&quot;dog&quot;, &quot;TargetTerm&quot;:&quot;dog&quot;}]</p>
     */
    @NameInMap("CustomTerms")
    public java.util.List<SubmitTranslationTaskRequestCustomTerms> customTerms;

    /**
     * <p>The translation task ID.</p>
     * <ul>
     * <li>The task ID obtained from the UploadTranslationFile operation.</li>
     * <li>You must specify either this parameter or BaseTaskId.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>f9c35b0453b</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <p>Specifies whether to use the new commercial billing. If you set this parameter to true, members without bound seats are allowed to submit translations, and billing occurs when the download link for the translated text is obtained for the first time. If you set this parameter to false or do not pass this parameter, the legacy billing method is used.</p>
     */
    @NameInMap("UseNewCommercialFlow")
    public Boolean useNewCommercialFlow;

    public static SubmitTranslationTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitTranslationTaskRequest self = new SubmitTranslationTaskRequest();
        return TeaModel.build(map, self);
    }

    public SubmitTranslationTaskRequest setAPIKey(String APIKey) {
        this.APIKey = APIKey;
        return this;
    }
    public String getAPIKey() {
        return this.APIKey;
    }

    public SubmitTranslationTaskRequest setBaseTaskId(String baseTaskId) {
        this.baseTaskId = baseTaskId;
        return this;
    }
    public String getBaseTaskId() {
        return this.baseTaskId;
    }

    public SubmitTranslationTaskRequest setConfig(SubmitTranslationTaskRequestConfig config) {
        this.config = config;
        return this;
    }
    public SubmitTranslationTaskRequestConfig getConfig() {
        return this.config;
    }

    public SubmitTranslationTaskRequest setCustomTerms(java.util.List<SubmitTranslationTaskRequestCustomTerms> customTerms) {
        this.customTerms = customTerms;
        return this;
    }
    public java.util.List<SubmitTranslationTaskRequestCustomTerms> getCustomTerms() {
        return this.customTerms;
    }

    public SubmitTranslationTaskRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public SubmitTranslationTaskRequest setUseNewCommercialFlow(Boolean useNewCommercialFlow) {
        this.useNewCommercialFlow = useNewCommercialFlow;
        return this;
    }
    public Boolean getUseNewCommercialFlow() {
        return this.useNewCommercialFlow;
    }

    public static class SubmitTranslationTaskRequestConfigVideoOutput extends TeaModel {
        /**
         * <p>Specifies whether to use custom subtitles.</p>
         */
        @NameInMap("CustomSubtitleEnabled")
        public Boolean customSubtitleEnabled;

        /**
         * <p>Specifies whether to generate dubbing for the translated text.</p>
         */
        @NameInMap("DubbingEnabled")
        public Boolean dubbingEnabled;

        /**
         * <p>Specifies whether to enable lip sync.</p>
         */
        @NameInMap("LipSyncEnabled")
        public Boolean lipSyncEnabled;

        /**
         * <p>Specifies whether to erase the subtitles in the original video.</p>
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

        public static SubmitTranslationTaskRequestConfigVideoOutput build(java.util.Map<String, ?> map) throws Exception {
            SubmitTranslationTaskRequestConfigVideoOutput self = new SubmitTranslationTaskRequestConfigVideoOutput();
            return TeaModel.build(map, self);
        }

        public SubmitTranslationTaskRequestConfigVideoOutput setCustomSubtitleEnabled(Boolean customSubtitleEnabled) {
            this.customSubtitleEnabled = customSubtitleEnabled;
            return this;
        }
        public Boolean getCustomSubtitleEnabled() {
            return this.customSubtitleEnabled;
        }

        public SubmitTranslationTaskRequestConfigVideoOutput setDubbingEnabled(Boolean dubbingEnabled) {
            this.dubbingEnabled = dubbingEnabled;
            return this;
        }
        public Boolean getDubbingEnabled() {
            return this.dubbingEnabled;
        }

        public SubmitTranslationTaskRequestConfigVideoOutput setLipSyncEnabled(Boolean lipSyncEnabled) {
            this.lipSyncEnabled = lipSyncEnabled;
            return this;
        }
        public Boolean getLipSyncEnabled() {
            return this.lipSyncEnabled;
        }

        public SubmitTranslationTaskRequestConfigVideoOutput setSourceSubtitleErased(Boolean sourceSubtitleErased) {
            this.sourceSubtitleErased = sourceSubtitleErased;
            return this;
        }
        public Boolean getSourceSubtitleErased() {
            return this.sourceSubtitleErased;
        }

        public SubmitTranslationTaskRequestConfigVideoOutput setSubtitleContent(String subtitleContent) {
            this.subtitleContent = subtitleContent;
            return this;
        }
        public String getSubtitleContent() {
            return this.subtitleContent;
        }

        public SubmitTranslationTaskRequestConfigVideoOutput setSubtitleEnabled(Boolean subtitleEnabled) {
            this.subtitleEnabled = subtitleEnabled;
            return this;
        }
        public Boolean getSubtitleEnabled() {
            return this.subtitleEnabled;
        }

        public SubmitTranslationTaskRequestConfigVideoOutput setSubtitleFileEnabled(Boolean subtitleFileEnabled) {
            this.subtitleFileEnabled = subtitleFileEnabled;
            return this;
        }
        public Boolean getSubtitleFileEnabled() {
            return this.subtitleFileEnabled;
        }

        public SubmitTranslationTaskRequestConfigVideoOutput setSubtitlePosition(String subtitlePosition) {
            this.subtitlePosition = subtitlePosition;
            return this;
        }
        public String getSubtitlePosition() {
            return this.subtitlePosition;
        }

    }

    public static class SubmitTranslationTaskRequestConfig extends TeaModel {
        /**
         * <p>The agent ID explicitly passed to the Agent Console platform.</p>
         * 
         * <strong>example:</strong>
         * <p>app-11111111</p>
         */
        @NameInMap("Agent")
        public String agent;

        /**
         * <p>The agent ID explicitly passed to the Agent Console platform.</p>
         * 
         * <strong>example:</strong>
         * <p>app-11111111</p>
         */
        @NameInMap("AgentId")
        public String agentId;

        /**
         * <p>The font.</p>
         * <ul>
         * <li>For a new task, obtain the font from the UploadTranslationFile operation.</li>
         * <li>For a historical task that is resubmitted for translation, obtain the font from the GetTranslationTask operation.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Arial</p>
         */
        @NameInMap("Font")
        public String font;

        /**
         * <p>The source language of the file.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        @NameInMap("SourceLanguage")
        public String sourceLanguage;

        /**
         * <p>The translation style. This parameter takes effect only when the file to be translated is a PPT file.</p>
         * 
         * <strong>example:</strong>
         * <p>minimal</p>
         */
        @NameInMap("Style")
        public String style;

        /**
         * <p>The target language.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>en</p>
         */
        @NameInMap("TargetLanguage")
        public String targetLanguage;

        /**
         * <p>The video subtitle and dubbing options. This parameter takes effect only for video tasks.</p>
         */
        @NameInMap("VideoOutput")
        public SubmitTranslationTaskRequestConfigVideoOutput videoOutput;

        public static SubmitTranslationTaskRequestConfig build(java.util.Map<String, ?> map) throws Exception {
            SubmitTranslationTaskRequestConfig self = new SubmitTranslationTaskRequestConfig();
            return TeaModel.build(map, self);
        }

        public SubmitTranslationTaskRequestConfig setAgent(String agent) {
            this.agent = agent;
            return this;
        }
        public String getAgent() {
            return this.agent;
        }

        public SubmitTranslationTaskRequestConfig setAgentId(String agentId) {
            this.agentId = agentId;
            return this;
        }
        public String getAgentId() {
            return this.agentId;
        }

        public SubmitTranslationTaskRequestConfig setFont(String font) {
            this.font = font;
            return this;
        }
        public String getFont() {
            return this.font;
        }

        public SubmitTranslationTaskRequestConfig setSourceLanguage(String sourceLanguage) {
            this.sourceLanguage = sourceLanguage;
            return this;
        }
        public String getSourceLanguage() {
            return this.sourceLanguage;
        }

        public SubmitTranslationTaskRequestConfig setStyle(String style) {
            this.style = style;
            return this;
        }
        public String getStyle() {
            return this.style;
        }

        public SubmitTranslationTaskRequestConfig setTargetLanguage(String targetLanguage) {
            this.targetLanguage = targetLanguage;
            return this;
        }
        public String getTargetLanguage() {
            return this.targetLanguage;
        }

        public SubmitTranslationTaskRequestConfig setVideoOutput(SubmitTranslationTaskRequestConfigVideoOutput videoOutput) {
            this.videoOutput = videoOutput;
            return this;
        }
        public SubmitTranslationTaskRequestConfigVideoOutput getVideoOutput() {
            return this.videoOutput;
        }

    }

    public static class SubmitTranslationTaskRequestCustomTerms extends TeaModel {
        /**
         * <p>The source term.</p>
         * 
         * <strong>example:</strong>
         * <p>dog</p>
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

        public static SubmitTranslationTaskRequestCustomTerms build(java.util.Map<String, ?> map) throws Exception {
            SubmitTranslationTaskRequestCustomTerms self = new SubmitTranslationTaskRequestCustomTerms();
            return TeaModel.build(map, self);
        }

        public SubmitTranslationTaskRequestCustomTerms setSourceTerm(String sourceTerm) {
            this.sourceTerm = sourceTerm;
            return this;
        }
        public String getSourceTerm() {
            return this.sourceTerm;
        }

        public SubmitTranslationTaskRequestCustomTerms setTargetTerm(String targetTerm) {
            this.targetTerm = targetTerm;
            return this;
        }
        public String getTargetTerm() {
            return this.targetTerm;
        }

    }

}
