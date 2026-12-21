// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth_intl20220809.models;

import com.aliyun.tea.*;

public class FaceQualityCheckResponseBody extends TeaModel {
    /**
     * <p>The return code.</p>
     * 
     * <strong>example:</strong>
     * <p>Success</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The returned message.</p>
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
     * <p>01A1E753-4906-5161-B1E5-80EB688D5920</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The returned result.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;Passed&quot;: &quot;Y&quot;,
     *     &quot;ExtFaceInfo&quot;: {
     *       &quot;FaceQualityScore&quot;: 74.39,
     *       &quot;SharpnessScore&quot;: 79.59,
     *       &quot;KaOcclusionScore&quot;: 100,
     *       &quot;OcclusionScore&quot;: 99.99,
     *       &quot;IlluminationScore&quot;: 79.3
     *     },
     *     &quot;SubCode&quot;: &quot;200&quot;,
     *     &quot;TransactionId&quot;: &quot;shsf35a86887d3c3e9**********&quot;
     *   }</p>
     */
    @NameInMap("Result")
    public FaceQualityCheckResponseBodyResult result;

    public static FaceQualityCheckResponseBody build(java.util.Map<String, ?> map) throws Exception {
        FaceQualityCheckResponseBody self = new FaceQualityCheckResponseBody();
        return TeaModel.build(map, self);
    }

    public FaceQualityCheckResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public FaceQualityCheckResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public FaceQualityCheckResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public FaceQualityCheckResponseBody setResult(FaceQualityCheckResponseBodyResult result) {
        this.result = result;
        return this;
    }
    public FaceQualityCheckResponseBodyResult getResult() {
        return this.result;
    }

    public static class FaceQualityCheckResponseBodyResultExtFaceInfo extends TeaModel {
        /**
         * <p>The overall quality score.</p>
         * 
         * <strong>example:</strong>
         * <p>39.04</p>
         */
        @NameInMap("FaceQualityScore")
        public Double faceQualityScore;

        /**
         * <p>The illumination score.</p>
         * 
         * <strong>example:</strong>
         * <p>0.02</p>
         */
        @NameInMap("IlluminationScore")
        public Double illuminationScore;

        /**
         * <p>The key area occlusion score.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("KaOcclusionScore")
        public Double kaOcclusionScore;

        /**
         * <p>The occlusion score.</p>
         * 
         * <strong>example:</strong>
         * <p>50.26</p>
         */
        @NameInMap("OcclusionScore")
        public Double occlusionScore;

        /**
         * <p>The sharpness score.</p>
         * 
         * <strong>example:</strong>
         * <p>86.47</p>
         */
        @NameInMap("SharpnessScore")
        public Double sharpnessScore;

        public static FaceQualityCheckResponseBodyResultExtFaceInfo build(java.util.Map<String, ?> map) throws Exception {
            FaceQualityCheckResponseBodyResultExtFaceInfo self = new FaceQualityCheckResponseBodyResultExtFaceInfo();
            return TeaModel.build(map, self);
        }

        public FaceQualityCheckResponseBodyResultExtFaceInfo setFaceQualityScore(Double faceQualityScore) {
            this.faceQualityScore = faceQualityScore;
            return this;
        }
        public Double getFaceQualityScore() {
            return this.faceQualityScore;
        }

        public FaceQualityCheckResponseBodyResultExtFaceInfo setIlluminationScore(Double illuminationScore) {
            this.illuminationScore = illuminationScore;
            return this;
        }
        public Double getIlluminationScore() {
            return this.illuminationScore;
        }

        public FaceQualityCheckResponseBodyResultExtFaceInfo setKaOcclusionScore(Double kaOcclusionScore) {
            this.kaOcclusionScore = kaOcclusionScore;
            return this;
        }
        public Double getKaOcclusionScore() {
            return this.kaOcclusionScore;
        }

        public FaceQualityCheckResponseBodyResultExtFaceInfo setOcclusionScore(Double occlusionScore) {
            this.occlusionScore = occlusionScore;
            return this;
        }
        public Double getOcclusionScore() {
            return this.occlusionScore;
        }

        public FaceQualityCheckResponseBodyResultExtFaceInfo setSharpnessScore(Double sharpnessScore) {
            this.sharpnessScore = sharpnessScore;
            return this;
        }
        public Double getSharpnessScore() {
            return this.sharpnessScore;
        }

    }

    public static class FaceQualityCheckResponseBodyResult extends TeaModel {
        /**
         * <p>The related result information.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;FaceQualityScore&quot;: 76.69,
         *   &quot;SharpnessScore&quot;: 60.78,
         *   &quot;KaOcclusionScore&quot;: 100,
         *   &quot;OcclusionScore&quot;: 99.99,
         *   &quot;IlluminationScore&quot;: 97.43
         * }</p>
         */
        @NameInMap("ExtFaceInfo")
        public FaceQualityCheckResponseBodyResultExtFaceInfo extFaceInfo;

        /**
         * <p>Indicates whether the authentication is passed. Valid values:</p>
         * <ul>
         * <li>Y: Passed.</li>
         * <li>N: Failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Y</p>
         */
        @NameInMap("Passed")
        public String passed;

        /**
         * <p>The description of the authentication result.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("SubCode")
        public String subCode;

        /**
         * <p>The unique identifier of the authentication request.</p>
         * 
         * <strong>example:</strong>
         * <p>shsf35a86887d3c3e937a2fed304764e</p>
         */
        @NameInMap("TransactionId")
        public String transactionId;

        public static FaceQualityCheckResponseBodyResult build(java.util.Map<String, ?> map) throws Exception {
            FaceQualityCheckResponseBodyResult self = new FaceQualityCheckResponseBodyResult();
            return TeaModel.build(map, self);
        }

        public FaceQualityCheckResponseBodyResult setExtFaceInfo(FaceQualityCheckResponseBodyResultExtFaceInfo extFaceInfo) {
            this.extFaceInfo = extFaceInfo;
            return this;
        }
        public FaceQualityCheckResponseBodyResultExtFaceInfo getExtFaceInfo() {
            return this.extFaceInfo;
        }

        public FaceQualityCheckResponseBodyResult setPassed(String passed) {
            this.passed = passed;
            return this;
        }
        public String getPassed() {
            return this.passed;
        }

        public FaceQualityCheckResponseBodyResult setSubCode(String subCode) {
            this.subCode = subCode;
            return this;
        }
        public String getSubCode() {
            return this.subCode;
        }

        public FaceQualityCheckResponseBodyResult setTransactionId(String transactionId) {
            this.transactionId = transactionId;
            return this;
        }
        public String getTransactionId() {
            return this.transactionId;
        }

    }

}
