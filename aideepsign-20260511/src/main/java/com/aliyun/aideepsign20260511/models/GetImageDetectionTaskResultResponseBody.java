// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class GetImageDetectionTaskResultResponseBody extends TeaModel {
    /**
     * <p><strong>Business error code</strong>. If the request is successful, OK is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The actual detection mode executed. Valid values:</p>
     * <ul>
     * <li>aigc: AIGC detection only.</li>
     * <li>tamper: Tampering detection.
     * This parameter is returned only when Status is succeeded.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>tamper</p>
     */
    @NameInMap("DetectMode")
    public String detectMode;

    /**
     * <p><strong>HTTP status code</strong>. If the request is successful, 200 is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The list of detection result labels. This parameter is returned only when Status is succeeded and AIGC detection is included. The label values and confidence ranges vary based on DetectMode. In aigc mode, AIGC generation identification labels are returned. In tamper mode, aigc or aips labels are returned with a confidence range of 0 to 1.</p>
     */
    @NameInMap("Labels")
    public java.util.List<GetImageDetectionTaskResultResponseBodyLabels> labels;

    /**
     * <p><strong>Additional information</strong>. If the request is successful, success is returned. If the task fails, the error message is returned. This parameter is returned only when Status is failed.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-E5F6-7890-ABCD-EF1234567890</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The task status. Valid values:</p>
     * <ul>
     * <li>pending: The task is waiting.</li>
     * <li>running: The task is running.</li>
     * <li>succeeded: The task is completed.</li>
     * <li>failed: The task failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>succeeded</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p><strong>Tampering detection results</strong>.</p>
     */
    @NameInMap("Tamper")
    public GetImageDetectionTaskResultResponseBodyTamper tamper;

    /**
     * <p>The task ID.</p>
     * 
     * <strong>example:</strong>
     * <p>f47ac10b-58cc-4372-a567-0e02b2c3d479</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static GetImageDetectionTaskResultResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetImageDetectionTaskResultResponseBody self = new GetImageDetectionTaskResultResponseBody();
        return TeaModel.build(map, self);
    }

    public GetImageDetectionTaskResultResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetImageDetectionTaskResultResponseBody setDetectMode(String detectMode) {
        this.detectMode = detectMode;
        return this;
    }
    public String getDetectMode() {
        return this.detectMode;
    }

    public GetImageDetectionTaskResultResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetImageDetectionTaskResultResponseBody setLabels(java.util.List<GetImageDetectionTaskResultResponseBodyLabels> labels) {
        this.labels = labels;
        return this;
    }
    public java.util.List<GetImageDetectionTaskResultResponseBodyLabels> getLabels() {
        return this.labels;
    }

    public GetImageDetectionTaskResultResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetImageDetectionTaskResultResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetImageDetectionTaskResultResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public GetImageDetectionTaskResultResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public GetImageDetectionTaskResultResponseBody setTamper(GetImageDetectionTaskResultResponseBodyTamper tamper) {
        this.tamper = tamper;
        return this;
    }
    public GetImageDetectionTaskResultResponseBodyTamper getTamper() {
        return this.tamper;
    }

    public GetImageDetectionTaskResultResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public static class GetImageDetectionTaskResultResponseBodyLabels extends TeaModel {
        /**
         * <p>The confidence level. Valid values: 0 to 1.</p>
         * 
         * <strong>example:</strong>
         * <p>0.9562</p>
         */
        @NameInMap("Confidence")
        public Float confidence;

        /**
         * <p>The detection label. When DetectMode is aigc, valid values are risk_aigc (the image is suspected to be generated by AIGC), risk_fake (the image is suspected to be a synthetic image), and risk_edit (the image is suspected to be edited by AI). When DetectMode is tamper, valid values are aigc (the AIGC detection score) and aips (the AI post-processing detection score).</p>
         * 
         * <strong>example:</strong>
         * <p>risk_aigc</p>
         */
        @NameInMap("Label")
        public String label;

        public static GetImageDetectionTaskResultResponseBodyLabels build(java.util.Map<String, ?> map) throws Exception {
            GetImageDetectionTaskResultResponseBodyLabels self = new GetImageDetectionTaskResultResponseBodyLabels();
            return TeaModel.build(map, self);
        }

        public GetImageDetectionTaskResultResponseBodyLabels setConfidence(Float confidence) {
            this.confidence = confidence;
            return this;
        }
        public Float getConfidence() {
            return this.confidence;
        }

        public GetImageDetectionTaskResultResponseBodyLabels setLabel(String label) {
            this.label = label;
            return this;
        }
        public String getLabel() {
            return this.label;
        }

    }

    public static class GetImageDetectionTaskResultResponseBodyTamperBaseResultsAigc extends TeaModel {
        /**
         * <p>The description of the AIGC detection result.</p>
         * 
         * <strong>example:</strong>
         * <p>Suspected AI-generated image</p>
         */
        @NameInMap("Desc")
        public String desc;

        /**
         * <p><strong>AIGC dimension risk label</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>High risk</p>
         */
        @NameInMap("Risk")
        public String risk;

        /**
         * <p>The AIGC detection score. Valid values: 0 to 1. A higher value indicates a higher probability that the image is generated by AI.</p>
         * 
         * <strong>example:</strong>
         * <p>0.47</p>
         */
        @NameInMap("Score")
        public Float score;

        public static GetImageDetectionTaskResultResponseBodyTamperBaseResultsAigc build(java.util.Map<String, ?> map) throws Exception {
            GetImageDetectionTaskResultResponseBodyTamperBaseResultsAigc self = new GetImageDetectionTaskResultResponseBodyTamperBaseResultsAigc();
            return TeaModel.build(map, self);
        }

        public GetImageDetectionTaskResultResponseBodyTamperBaseResultsAigc setDesc(String desc) {
            this.desc = desc;
            return this;
        }
        public String getDesc() {
            return this.desc;
        }

        public GetImageDetectionTaskResultResponseBodyTamperBaseResultsAigc setRisk(String risk) {
            this.risk = risk;
            return this;
        }
        public String getRisk() {
            return this.risk;
        }

        public GetImageDetectionTaskResultResponseBodyTamperBaseResultsAigc setScore(Float score) {
            this.score = score;
            return this;
        }
        public Float getScore() {
            return this.score;
        }

    }

    public static class GetImageDetectionTaskResultResponseBodyTamperBaseResultsAips extends TeaModel {
        /**
         * <p>The description of the AI post-processing detection result.</p>
         * 
         * <strong>example:</strong>
         * <p>No AI post-processing traces found</p>
         */
        @NameInMap("Desc")
        public String desc;

        /**
         * <p>The local PS/AI editing dimension risk label.</p>
         * 
         * <strong>example:</strong>
         * <p>High risk</p>
         */
        @NameInMap("Risk")
        public String risk;

        /**
         * <p>The AI post-processing detection score. Valid values: 0 to 1. A higher value indicates a higher probability of AI post-processing.</p>
         * 
         * <strong>example:</strong>
         * <p>0.12</p>
         */
        @NameInMap("Score")
        public Float score;

        public static GetImageDetectionTaskResultResponseBodyTamperBaseResultsAips build(java.util.Map<String, ?> map) throws Exception {
            GetImageDetectionTaskResultResponseBodyTamperBaseResultsAips self = new GetImageDetectionTaskResultResponseBodyTamperBaseResultsAips();
            return TeaModel.build(map, self);
        }

        public GetImageDetectionTaskResultResponseBodyTamperBaseResultsAips setDesc(String desc) {
            this.desc = desc;
            return this;
        }
        public String getDesc() {
            return this.desc;
        }

        public GetImageDetectionTaskResultResponseBodyTamperBaseResultsAips setRisk(String risk) {
            this.risk = risk;
            return this;
        }
        public String getRisk() {
            return this.risk;
        }

        public GetImageDetectionTaskResultResponseBodyTamperBaseResultsAips setScore(Float score) {
            this.score = score;
            return this;
        }
        public Float getScore() {
            return this.score;
        }

    }

    public static class GetImageDetectionTaskResultResponseBodyTamperBaseResultsPsLocItems extends TeaModel {
        /**
         * <p>The bounding box coordinates of the tampered region, in the format of [x1, y1, x2, y2].</p>
         * 
         * <strong>example:</strong>
         * <p>[120.0, 80.0, 350.0, 260.0]</p>
         */
        @NameInMap("Bbox")
        public java.util.List<Float> bbox;

        /**
         * <p>The tampering confidence of the region. Valid values: 0 to 1.</p>
         * 
         * <strong>example:</strong>
         * <p>0.67</p>
         */
        @NameInMap("Score")
        public Float score;

        public static GetImageDetectionTaskResultResponseBodyTamperBaseResultsPsLocItems build(java.util.Map<String, ?> map) throws Exception {
            GetImageDetectionTaskResultResponseBodyTamperBaseResultsPsLocItems self = new GetImageDetectionTaskResultResponseBodyTamperBaseResultsPsLocItems();
            return TeaModel.build(map, self);
        }

        public GetImageDetectionTaskResultResponseBodyTamperBaseResultsPsLocItems setBbox(java.util.List<Float> bbox) {
            this.bbox = bbox;
            return this;
        }
        public java.util.List<Float> getBbox() {
            return this.bbox;
        }

        public GetImageDetectionTaskResultResponseBodyTamperBaseResultsPsLocItems setScore(Float score) {
            this.score = score;
            return this;
        }
        public Float getScore() {
            return this.score;
        }

    }

    public static class GetImageDetectionTaskResultResponseBodyTamperBaseResultsPsLoc extends TeaModel {
        /**
         * <p>The description of the PS tampering localization result.</p>
         * 
         * <strong>example:</strong>
         * <p>1 suspected PS-modified region found</p>
         */
        @NameInMap("Desc")
        public String desc;

        /**
         * <p>The list of tampered regions.</p>
         */
        @NameInMap("Items")
        public java.util.List<GetImageDetectionTaskResultResponseBodyTamperBaseResultsPsLocItems> items;

        public static GetImageDetectionTaskResultResponseBodyTamperBaseResultsPsLoc build(java.util.Map<String, ?> map) throws Exception {
            GetImageDetectionTaskResultResponseBodyTamperBaseResultsPsLoc self = new GetImageDetectionTaskResultResponseBodyTamperBaseResultsPsLoc();
            return TeaModel.build(map, self);
        }

        public GetImageDetectionTaskResultResponseBodyTamperBaseResultsPsLoc setDesc(String desc) {
            this.desc = desc;
            return this;
        }
        public String getDesc() {
            return this.desc;
        }

        public GetImageDetectionTaskResultResponseBodyTamperBaseResultsPsLoc setItems(java.util.List<GetImageDetectionTaskResultResponseBodyTamperBaseResultsPsLocItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<GetImageDetectionTaskResultResponseBodyTamperBaseResultsPsLocItems> getItems() {
            return this.items;
        }

    }

    public static class GetImageDetectionTaskResultResponseBodyTamperBaseResultsRecap extends TeaModel {
        /**
         * <p>The description of the recapture/copy detection result.</p>
         * 
         * <strong>example:</strong>
         * <p>Recapture detection score</p>
         */
        @NameInMap("Desc")
        public String desc;

        /**
         * <p>The recapture/copy dimension risk label.</p>
         * 
         * <strong>example:</strong>
         * <p>High risk</p>
         */
        @NameInMap("Risk")
        public String risk;

        /**
         * <p><strong>Recapture/copy detection score</strong>. Valid values: 0 to 1. A higher value indicates a higher probability of recapture or copying.</p>
         * 
         * <strong>example:</strong>
         * <p>0.9998</p>
         */
        @NameInMap("Score")
        public Float score;

        public static GetImageDetectionTaskResultResponseBodyTamperBaseResultsRecap build(java.util.Map<String, ?> map) throws Exception {
            GetImageDetectionTaskResultResponseBodyTamperBaseResultsRecap self = new GetImageDetectionTaskResultResponseBodyTamperBaseResultsRecap();
            return TeaModel.build(map, self);
        }

        public GetImageDetectionTaskResultResponseBodyTamperBaseResultsRecap setDesc(String desc) {
            this.desc = desc;
            return this;
        }
        public String getDesc() {
            return this.desc;
        }

        public GetImageDetectionTaskResultResponseBodyTamperBaseResultsRecap setRisk(String risk) {
            this.risk = risk;
            return this;
        }
        public String getRisk() {
            return this.risk;
        }

        public GetImageDetectionTaskResultResponseBodyTamperBaseResultsRecap setScore(Float score) {
            this.score = score;
            return this;
        }
        public Float getScore() {
            return this.score;
        }

    }

    public static class GetImageDetectionTaskResultResponseBodyTamperBaseResults extends TeaModel {
        /**
         * <p><strong>AIGC detection</strong>.</p>
         */
        @NameInMap("Aigc")
        public GetImageDetectionTaskResultResponseBodyTamperBaseResultsAigc aigc;

        /**
         * <p>The AI post-processing detection score.</p>
         */
        @NameInMap("Aips")
        public GetImageDetectionTaskResultResponseBodyTamperBaseResultsAips aips;

        /**
         * <p>The image type.</p>
         * 
         * <strong>example:</strong>
         * <p>natural</p>
         */
        @NameInMap("ImgType")
        public String imgType;

        /**
         * <p>The PS tampering localization results.</p>
         */
        @NameInMap("PsLoc")
        public GetImageDetectionTaskResultResponseBodyTamperBaseResultsPsLoc psLoc;

        /**
         * <p><strong>Recapture/copy detection</strong>.</p>
         */
        @NameInMap("Recap")
        public GetImageDetectionTaskResultResponseBodyTamperBaseResultsRecap recap;

        public static GetImageDetectionTaskResultResponseBodyTamperBaseResults build(java.util.Map<String, ?> map) throws Exception {
            GetImageDetectionTaskResultResponseBodyTamperBaseResults self = new GetImageDetectionTaskResultResponseBodyTamperBaseResults();
            return TeaModel.build(map, self);
        }

        public GetImageDetectionTaskResultResponseBodyTamperBaseResults setAigc(GetImageDetectionTaskResultResponseBodyTamperBaseResultsAigc aigc) {
            this.aigc = aigc;
            return this;
        }
        public GetImageDetectionTaskResultResponseBodyTamperBaseResultsAigc getAigc() {
            return this.aigc;
        }

        public GetImageDetectionTaskResultResponseBodyTamperBaseResults setAips(GetImageDetectionTaskResultResponseBodyTamperBaseResultsAips aips) {
            this.aips = aips;
            return this;
        }
        public GetImageDetectionTaskResultResponseBodyTamperBaseResultsAips getAips() {
            return this.aips;
        }

        public GetImageDetectionTaskResultResponseBodyTamperBaseResults setImgType(String imgType) {
            this.imgType = imgType;
            return this;
        }
        public String getImgType() {
            return this.imgType;
        }

        public GetImageDetectionTaskResultResponseBodyTamperBaseResults setPsLoc(GetImageDetectionTaskResultResponseBodyTamperBaseResultsPsLoc psLoc) {
            this.psLoc = psLoc;
            return this;
        }
        public GetImageDetectionTaskResultResponseBodyTamperBaseResultsPsLoc getPsLoc() {
            return this.psLoc;
        }

        public GetImageDetectionTaskResultResponseBodyTamperBaseResults setRecap(GetImageDetectionTaskResultResponseBodyTamperBaseResultsRecap recap) {
            this.recap = recap;
            return this;
        }
        public GetImageDetectionTaskResultResponseBodyTamperBaseResultsRecap getRecap() {
            return this.recap;
        }

    }

    public static class GetImageDetectionTaskResultResponseBodyTamper extends TeaModel {
        /**
         * <p>The AI visible watermark. This parameter is generated only in large model mode and is empty in small model mode.</p>
         * 
         * <strong>example:</strong>
         * <p>Yes</p>
         */
        @NameInMap("AiWatermark")
        public String aiWatermark;

        /**
         * <p><strong>Basic algorithm detection results</strong>, which include multi-dimensional detection scores and risk labels.</p>
         */
        @NameInMap("BaseResults")
        public GetImageDetectionTaskResultResponseBodyTamperBaseResults baseResults;

        /**
         * <p>The final conclusion.</p>
         * 
         * <strong>example:</strong>
         * <p>The metadata data analytics result is verified as high risk.</p>
         */
        @NameInMap("FinalConclusion")
        public String finalConclusion;

        /**
         * <p>The comprehensive analysis results of the large model.</p>
         * 
         * <strong>example:</strong>
         * <p>The image is detected to have AI generation traces, with an AIGC detection score of 0.95. Further verification of the image source is recommended</p>
         */
        @NameInMap("LlmResult")
        public String llmResult;

        /**
         * <p>The metadata AI flag. This parameter is always returned.</p>
         * 
         * <strong>example:</strong>
         * <p>High risk</p>
         */
        @NameInMap("MetadataAiFlag")
        public String metadataAiFlag;

        /**
         * <p>The source of the metadata AI flag. This parameter is generated only in large model mode and is empty in small model mode.</p>
         * 
         * <strong>example:</strong>
         * <p>Tongyi</p>
         */
        @NameInMap("MetadataAiSource")
        public String metadataAiSource;

        /**
         * <p><strong>Determination result</strong>. This parameter is always returned.</p>
         * 
         * <strong>example:</strong>
         * <p>High risk</p>
         */
        @NameInMap("RiskLevel")
        public String riskLevel;

        public static GetImageDetectionTaskResultResponseBodyTamper build(java.util.Map<String, ?> map) throws Exception {
            GetImageDetectionTaskResultResponseBodyTamper self = new GetImageDetectionTaskResultResponseBodyTamper();
            return TeaModel.build(map, self);
        }

        public GetImageDetectionTaskResultResponseBodyTamper setAiWatermark(String aiWatermark) {
            this.aiWatermark = aiWatermark;
            return this;
        }
        public String getAiWatermark() {
            return this.aiWatermark;
        }

        public GetImageDetectionTaskResultResponseBodyTamper setBaseResults(GetImageDetectionTaskResultResponseBodyTamperBaseResults baseResults) {
            this.baseResults = baseResults;
            return this;
        }
        public GetImageDetectionTaskResultResponseBodyTamperBaseResults getBaseResults() {
            return this.baseResults;
        }

        public GetImageDetectionTaskResultResponseBodyTamper setFinalConclusion(String finalConclusion) {
            this.finalConclusion = finalConclusion;
            return this;
        }
        public String getFinalConclusion() {
            return this.finalConclusion;
        }

        public GetImageDetectionTaskResultResponseBodyTamper setLlmResult(String llmResult) {
            this.llmResult = llmResult;
            return this;
        }
        public String getLlmResult() {
            return this.llmResult;
        }

        public GetImageDetectionTaskResultResponseBodyTamper setMetadataAiFlag(String metadataAiFlag) {
            this.metadataAiFlag = metadataAiFlag;
            return this;
        }
        public String getMetadataAiFlag() {
            return this.metadataAiFlag;
        }

        public GetImageDetectionTaskResultResponseBodyTamper setMetadataAiSource(String metadataAiSource) {
            this.metadataAiSource = metadataAiSource;
            return this;
        }
        public String getMetadataAiSource() {
            return this.metadataAiSource;
        }

        public GetImageDetectionTaskResultResponseBodyTamper setRiskLevel(String riskLevel) {
            this.riskLevel = riskLevel;
            return this;
        }
        public String getRiskLevel() {
            return this.riskLevel;
        }

    }

}
