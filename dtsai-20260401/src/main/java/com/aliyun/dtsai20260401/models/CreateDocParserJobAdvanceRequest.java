// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dtsai20260401.models;

import com.aliyun.tea.*;

public class CreateDocParserJobAdvanceRequest extends TeaModel {
    /**
     * <p>The agent name.</p>
     * 
     * <strong>example:</strong>
     * <p>codex</p>
     */
    @NameInMap("AgentName")
    public String agentName;

    /**
     * <p>The language hint for Automatic Speech Recognition (ASR). Valid values: auto, zh, and en. Default value: auto. When auto is used, the language field in the result is empty.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("AsrLanguage")
    public String asrLanguage;

    /**
     * <p>Specifies whether to output segmented audio clips to OSS. Default value: true.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("AudioClipOutput")
    public Boolean audioClipOutput;

    /**
     * <p>The audio chunk window duration in seconds. This parameter takes effect only for pure audio. Valid values: 10 to 600. If this parameter is passed in a video request, an InvalidParameter error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("AudioWindowSeconds")
    public Integer audioWindowSeconds;

    /**
     * <p>Specifies whether to generate a one-sentence summary for each segment. Default value: true.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ChunkSummary")
    public Boolean chunkSummary;

    /**
     * <p>Specifies whether to extract the table of contents and section structure of the document. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DocumentStructure")
    public Boolean documentStructure;

    /**
     * <p>The format of the input file. Valid values:</p>
     * <ul>
     * <li><p><strong>pdf</strong>: PDF file.</p>
     * </li>
     * <li><p><strong>docx</strong>: Word document (DOCX format).</p>
     * </li>
     * <li><p><strong>doc</strong>: Word document (DOC format).</p>
     * </li>
     * <li><p><strong>pptx</strong>: PowerPoint presentation (PPTX format).</p>
     * </li>
     * <li><p><strong>ppt</strong>: PowerPoint presentation (PPT format).</p>
     * </li>
     * <li><p><strong>txt</strong>: Plain text file.</p>
     * </li>
     * <li><p><strong>md</strong>: Markdown file.</p>
     * </li>
     * <li><p><strong>png</strong>: PNG image.</p>
     * </li>
     * <li><p><strong>jpg</strong>: JPG image.</p>
     * </li>
     * <li><p><strong>jpeg</strong>: JPEG image.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pdf</p>
     */
    @NameInMap("FileFormat")
    public String fileFormat;

    /**
     * <p>The name of the file. The name must include the file name extension.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>document.pdf</p>
     */
    @NameInMap("FileName")
    public String fileName;

    /**
     * <p>The HTTP or HTTPS URL of the file to be parsed.</p>
     * <blockquote>
     * <p>SDKs in various languages also provide the <code>CreateDocParserJobAdvance</code> method, which allows you to directly pass a local file stream (such as InputStream in Java) without uploading the file to OSS and constructing a FileUrl in advance. When you use the Advance method, use the <code>FileUrlObject</code> parameter (file stream) instead of the <code>FileUrl</code> parameter (URL string), and keep other request parameters unchanged. The SDK automatically performs the following operations:</p>
     * <ol>
     * <li>Obtains temporary OSS upload credentials.</li>
     * <li>Uploads the file stream directly to OSS.</li>
     * <li>Calls the CreateDocParserJob operation by using the generated OSS URL.</li>
     * </ol>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p><a href="https://xxx.oss-cn-beijing.aliyuncs.com/document.pdf?Expires=xxx&OSSAccessKeyId=xxx&Signature=xxx">https://xxx.oss-cn-beijing.aliyuncs.com/document.pdf?Expires=xxx&amp;OSSAccessKeyId=xxx&amp;Signature=xxx</a></p>
     */
    @NameInMap("FileUrl")
    public java.io.InputStream fileUrlObject;

    /**
     * <p>Specifies whether to output the original images of keyframes to OSS. This parameter takes effect only for videos. Default value: true. The media references in the result are oss:// protocol addresses, and the caller must have OSS permissions to read them.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("FrameOutput")
    public Boolean frameOutput;

    /**
     * <p>Specifies whether to generate a global summary for the entire media. Default value: true.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("GlobalSummary")
    public Boolean globalSummary;

    /**
     * <p>The image hosting mode. Valid values: ignore, base64, placeholder, and oss. Default value: oss. In oss mode, image links are returned in the body text.</p>
     * 
     * <strong>example:</strong>
     * <p>ignore</p>
     */
    @NameInMap("ImageMode")
    public String imageMode;

    /**
     * <p>Specifies whether to generate image understanding text. Valid values: full and none. Default value: full.</p>
     * 
     * <strong>example:</strong>
     * <p>full</p>
     */
    @NameInMap("ImageUnderstanding")
    public String imageUnderstanding;

    /**
     * <p>The media chunk interval in seconds. This parameter takes effect only for videos. It specifies the duration of each segment in seconds when the interval strategy is used. Valid values: 5 to 600.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("MediaChunkIntervalSeconds")
    public Integer mediaChunkIntervalSeconds;

    /**
     * <p>The chunking strategy. This parameter takes effect only for videos. Valid values: scene and interval. Default value: scene. In scene mode, the video is chunked by scene. In interval mode, the video is chunked at fixed intervals.</p>
     * 
     * <strong>example:</strong>
     * <p>scene</p>
     */
    @NameInMap("MediaChunkStrategy")
    public String mediaChunkStrategy;

    /**
     * <p>The number of frames extracted per minute. This parameter takes effect only for videos. Valid values: 0 to 30. A value of 0 indicates that the dynamic frame budget is disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("MediaFramesPerMinute")
    public Double mediaFramesPerMinute;

    /**
     * <p>The maximum media frame budget. This parameter takes effect only for videos. It specifies the upper limit of the frame budget. Valid values: 1 to 600. If the lower limit is also set, the lower limit cannot be greater than the upper limit.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("MediaMaxFrameBudget")
    public Integer mediaMaxFrameBudget;

    /**
     * <p>The minimum media frame budget. This parameter takes effect only for videos. It specifies the lower limit of the frame budget. Valid values: 1 to 600. If the upper limit is also set, the lower limit cannot be greater than the upper limit.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MediaMinFrameBudget")
    public Integer mediaMinFrameBudget;

    /**
     * <p>The OSS file URL.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://pop-file-upload-cn-beijing.oss-cn-beijing.aliyuncs.com/121852226">https://pop-file-upload-cn-beijing.oss-cn-beijing.aliyuncs.com/121852226</a>****</p>
     */
    @NameInMap("OssFileUrl")
    public String ossFileUrl;

    /**
     * <p>The output format of the parsing result. Valid values:</p>
     * <ul>
     * <li><strong>markdown</strong>: Markdown format.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>markdown</p>
     */
    @NameInMap("OutputFormat")
    public String outputFormat;

    /**
     * <p>The parsing scene. This parameter takes effect only for document and image parsing. Valid values: general and formula_ocr. Default value: general. In formula_ocr mode, full-page OCR is performed, and formulas are output in LaTeX format.</p>
     * 
     * <strong>example:</strong>
     * <p>formula_ocr</p>
     */
    @NameInMap("ParseScene")
    public String parseScene;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>Reserved for system use. You do not need to specify this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("Reserved")
    public java.util.Map<String, ?> reserved;

    /**
     * <p>The response mode. Valid values: async and sync. Default value: async. In async mode, only the JobId is returned, and the caller must poll for the result. In sync mode, the parsing result is returned synchronously within the same request. For more information, see the response description below.</p>
     * 
     * <strong>example:</strong>
     * <p>sync</p>
     */
    @NameInMap("ResponseMode")
    public String responseMode;

    /**
     * <p>The result return method. Valid values: content and url. Default value: content. In content mode, the Markdown body text is returned. In url mode, a temporary OSS download URL is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>content</p>
     */
    @NameInMap("ResultType")
    public String resultType;

    /**
     * <p>The table format. Valid values: html and markdown. Default value: markdown.</p>
     * 
     * <strong>example:</strong>
     * <p>html</p>
     */
    @NameInMap("TableFormat")
    public String tableFormat;

    public static CreateDocParserJobAdvanceRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDocParserJobAdvanceRequest self = new CreateDocParserJobAdvanceRequest();
        return TeaModel.build(map, self);
    }

    public CreateDocParserJobAdvanceRequest setAgentName(String agentName) {
        this.agentName = agentName;
        return this;
    }
    public String getAgentName() {
        return this.agentName;
    }

    public CreateDocParserJobAdvanceRequest setAsrLanguage(String asrLanguage) {
        this.asrLanguage = asrLanguage;
        return this;
    }
    public String getAsrLanguage() {
        return this.asrLanguage;
    }

    public CreateDocParserJobAdvanceRequest setAudioClipOutput(Boolean audioClipOutput) {
        this.audioClipOutput = audioClipOutput;
        return this;
    }
    public Boolean getAudioClipOutput() {
        return this.audioClipOutput;
    }

    public CreateDocParserJobAdvanceRequest setAudioWindowSeconds(Integer audioWindowSeconds) {
        this.audioWindowSeconds = audioWindowSeconds;
        return this;
    }
    public Integer getAudioWindowSeconds() {
        return this.audioWindowSeconds;
    }

    public CreateDocParserJobAdvanceRequest setChunkSummary(Boolean chunkSummary) {
        this.chunkSummary = chunkSummary;
        return this;
    }
    public Boolean getChunkSummary() {
        return this.chunkSummary;
    }

    public CreateDocParserJobAdvanceRequest setDocumentStructure(Boolean documentStructure) {
        this.documentStructure = documentStructure;
        return this;
    }
    public Boolean getDocumentStructure() {
        return this.documentStructure;
    }

    public CreateDocParserJobAdvanceRequest setFileFormat(String fileFormat) {
        this.fileFormat = fileFormat;
        return this;
    }
    public String getFileFormat() {
        return this.fileFormat;
    }

    public CreateDocParserJobAdvanceRequest setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }
    public String getFileName() {
        return this.fileName;
    }

    public CreateDocParserJobAdvanceRequest setFileUrlObject(java.io.InputStream fileUrlObject) {
        this.fileUrlObject = fileUrlObject;
        return this;
    }
    public java.io.InputStream getFileUrlObject() {
        return this.fileUrlObject;
    }

    public CreateDocParserJobAdvanceRequest setFrameOutput(Boolean frameOutput) {
        this.frameOutput = frameOutput;
        return this;
    }
    public Boolean getFrameOutput() {
        return this.frameOutput;
    }

    public CreateDocParserJobAdvanceRequest setGlobalSummary(Boolean globalSummary) {
        this.globalSummary = globalSummary;
        return this;
    }
    public Boolean getGlobalSummary() {
        return this.globalSummary;
    }

    public CreateDocParserJobAdvanceRequest setImageMode(String imageMode) {
        this.imageMode = imageMode;
        return this;
    }
    public String getImageMode() {
        return this.imageMode;
    }

    public CreateDocParserJobAdvanceRequest setImageUnderstanding(String imageUnderstanding) {
        this.imageUnderstanding = imageUnderstanding;
        return this;
    }
    public String getImageUnderstanding() {
        return this.imageUnderstanding;
    }

    public CreateDocParserJobAdvanceRequest setMediaChunkIntervalSeconds(Integer mediaChunkIntervalSeconds) {
        this.mediaChunkIntervalSeconds = mediaChunkIntervalSeconds;
        return this;
    }
    public Integer getMediaChunkIntervalSeconds() {
        return this.mediaChunkIntervalSeconds;
    }

    public CreateDocParserJobAdvanceRequest setMediaChunkStrategy(String mediaChunkStrategy) {
        this.mediaChunkStrategy = mediaChunkStrategy;
        return this;
    }
    public String getMediaChunkStrategy() {
        return this.mediaChunkStrategy;
    }

    public CreateDocParserJobAdvanceRequest setMediaFramesPerMinute(Double mediaFramesPerMinute) {
        this.mediaFramesPerMinute = mediaFramesPerMinute;
        return this;
    }
    public Double getMediaFramesPerMinute() {
        return this.mediaFramesPerMinute;
    }

    public CreateDocParserJobAdvanceRequest setMediaMaxFrameBudget(Integer mediaMaxFrameBudget) {
        this.mediaMaxFrameBudget = mediaMaxFrameBudget;
        return this;
    }
    public Integer getMediaMaxFrameBudget() {
        return this.mediaMaxFrameBudget;
    }

    public CreateDocParserJobAdvanceRequest setMediaMinFrameBudget(Integer mediaMinFrameBudget) {
        this.mediaMinFrameBudget = mediaMinFrameBudget;
        return this;
    }
    public Integer getMediaMinFrameBudget() {
        return this.mediaMinFrameBudget;
    }

    public CreateDocParserJobAdvanceRequest setOssFileUrl(String ossFileUrl) {
        this.ossFileUrl = ossFileUrl;
        return this;
    }
    public String getOssFileUrl() {
        return this.ossFileUrl;
    }

    public CreateDocParserJobAdvanceRequest setOutputFormat(String outputFormat) {
        this.outputFormat = outputFormat;
        return this;
    }
    public String getOutputFormat() {
        return this.outputFormat;
    }

    public CreateDocParserJobAdvanceRequest setParseScene(String parseScene) {
        this.parseScene = parseScene;
        return this;
    }
    public String getParseScene() {
        return this.parseScene;
    }

    public CreateDocParserJobAdvanceRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateDocParserJobAdvanceRequest setReserved(java.util.Map<String, ?> reserved) {
        this.reserved = reserved;
        return this;
    }
    public java.util.Map<String, ?> getReserved() {
        return this.reserved;
    }

    public CreateDocParserJobAdvanceRequest setResponseMode(String responseMode) {
        this.responseMode = responseMode;
        return this;
    }
    public String getResponseMode() {
        return this.responseMode;
    }

    public CreateDocParserJobAdvanceRequest setResultType(String resultType) {
        this.resultType = resultType;
        return this;
    }
    public String getResultType() {
        return this.resultType;
    }

    public CreateDocParserJobAdvanceRequest setTableFormat(String tableFormat) {
        this.tableFormat = tableFormat;
        return this;
    }
    public String getTableFormat() {
        return this.tableFormat;
    }

}
