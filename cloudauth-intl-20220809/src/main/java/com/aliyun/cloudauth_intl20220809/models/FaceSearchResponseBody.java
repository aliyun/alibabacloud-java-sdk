// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth_intl20220809.models;

import com.aliyun.tea.*;

public class FaceSearchResponseBody extends TeaModel {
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
     * <p>01A2106E-8705-599A-8435-E2F11C18D96C</p>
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
     *     &quot;TransactionId&quot;: &quot;hksb7ba1b28130d24e015d694361****&quot;
     *   }</p>
     */
    @NameInMap("Result")
    public FaceSearchResponseBodyResult result;

    public static FaceSearchResponseBody build(java.util.Map<String, ?> map) throws Exception {
        FaceSearchResponseBody self = new FaceSearchResponseBody();
        return TeaModel.build(map, self);
    }

    public FaceSearchResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public FaceSearchResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public FaceSearchResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public FaceSearchResponseBody setResult(FaceSearchResponseBodyResult result) {
        this.result = result;
        return this;
    }
    public FaceSearchResponseBodyResult getResult() {
        return this.result;
    }

    public static class FaceSearchResponseBodyResultExtFaceInfo extends TeaModel {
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

        public static FaceSearchResponseBodyResultExtFaceInfo build(java.util.Map<String, ?> map) throws Exception {
            FaceSearchResponseBodyResultExtFaceInfo self = new FaceSearchResponseBodyResultExtFaceInfo();
            return TeaModel.build(map, self);
        }

        public FaceSearchResponseBodyResultExtFaceInfo setFaceQualityScore(Double faceQualityScore) {
            this.faceQualityScore = faceQualityScore;
            return this;
        }
        public Double getFaceQualityScore() {
            return this.faceQualityScore;
        }

        public FaceSearchResponseBodyResultExtFaceInfo setIlluminationScore(Double illuminationScore) {
            this.illuminationScore = illuminationScore;
            return this;
        }
        public Double getIlluminationScore() {
            return this.illuminationScore;
        }

        public FaceSearchResponseBodyResultExtFaceInfo setKaOcclusionScore(Double kaOcclusionScore) {
            this.kaOcclusionScore = kaOcclusionScore;
            return this;
        }
        public Double getKaOcclusionScore() {
            return this.kaOcclusionScore;
        }

        public FaceSearchResponseBodyResultExtFaceInfo setOcclusionScore(Double occlusionScore) {
            this.occlusionScore = occlusionScore;
            return this;
        }
        public Double getOcclusionScore() {
            return this.occlusionScore;
        }

        public FaceSearchResponseBodyResultExtFaceInfo setSharpnessScore(Double sharpnessScore) {
            this.sharpnessScore = sharpnessScore;
            return this;
        }
        public Double getSharpnessScore() {
            return this.sharpnessScore;
        }

    }

    public static class FaceSearchResponseBodyResult extends TeaModel {
        /**
         * <p>The duplicate face search result. This parameter is returned when a similar face is retrieved.</p>
         * <p>The returned fields are defined as follows:</p>
         * <ul>
         * <li>faceGroupCode: the code of the face library to which the similar face belongs.</li>
         * <li>faceId: the ID of the similar face.</li>
         * <li>merchantUserId: the unique user ID of the similar face.</li>
         * <li>score: the similarity score of the similar face.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>[
         *     {
         *         &quot;faceGroupCode&quot;: &quot;sg7<strong><strong>uzt&quot;,
         *         &quot;faceId&quot;: &quot;f5a921</strong></strong><em><strong>9e792ec84c8f0ca592a&quot;,
         *         &quot;merchantUserId&quot;: &quot;fa</strong></em>*01&quot;
         *     }
         * ]</p>
         */
        @NameInMap("DuplicateFace")
        public String duplicateFace;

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
        public FaceSearchResponseBodyResultExtFaceInfo extFaceInfo;

        /**
         * <p>Indicates whether the authentication is passed.</p>
         * <ul>
         * <li>Y: passed.</li>
         * <li>N: not passed.</li>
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
         * <p>hksb7ba1b28130d24e015d694361****</p>
         */
        @NameInMap("TransactionId")
        public String transactionId;

        public static FaceSearchResponseBodyResult build(java.util.Map<String, ?> map) throws Exception {
            FaceSearchResponseBodyResult self = new FaceSearchResponseBodyResult();
            return TeaModel.build(map, self);
        }

        public FaceSearchResponseBodyResult setDuplicateFace(String duplicateFace) {
            this.duplicateFace = duplicateFace;
            return this;
        }
        public String getDuplicateFace() {
            return this.duplicateFace;
        }

        public FaceSearchResponseBodyResult setExtFaceInfo(FaceSearchResponseBodyResultExtFaceInfo extFaceInfo) {
            this.extFaceInfo = extFaceInfo;
            return this;
        }
        public FaceSearchResponseBodyResultExtFaceInfo getExtFaceInfo() {
            return this.extFaceInfo;
        }

        public FaceSearchResponseBodyResult setPassed(String passed) {
            this.passed = passed;
            return this;
        }
        public String getPassed() {
            return this.passed;
        }

        public FaceSearchResponseBodyResult setSubCode(String subCode) {
            this.subCode = subCode;
            return this;
        }
        public String getSubCode() {
            return this.subCode;
        }

        public FaceSearchResponseBodyResult setTransactionId(String transactionId) {
            this.transactionId = transactionId;
            return this;
        }
        public String getTransactionId() {
            return this.transactionId;
        }

    }

}
