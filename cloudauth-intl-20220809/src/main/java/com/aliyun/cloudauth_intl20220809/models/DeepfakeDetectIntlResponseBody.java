// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth_intl20220809.models;

import com.aliyun.tea.*;

public class DeepfakeDetectIntlResponseBody extends TeaModel {
    /**
     * <p>The return code. A value of 200 indicates that the request is successful. Other values indicate that the request failed.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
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
     * <p>8FC3D6AC-9FED-4311-8DA7-C4BF47D9F260</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The returned result.</p>
     */
    @NameInMap("ResultObject")
    public DeepfakeDetectIntlResponseBodyResultObject resultObject;

    public static DeepfakeDetectIntlResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeepfakeDetectIntlResponseBody self = new DeepfakeDetectIntlResponseBody();
        return TeaModel.build(map, self);
    }

    public DeepfakeDetectIntlResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DeepfakeDetectIntlResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DeepfakeDetectIntlResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DeepfakeDetectIntlResponseBody setResultObject(DeepfakeDetectIntlResponseBodyResultObject resultObject) {
        this.resultObject = resultObject;
        return this;
    }
    public DeepfakeDetectIntlResponseBodyResultObject getResultObject() {
        return this.resultObject;
    }

    public static class DeepfakeDetectIntlResponseBodyResultObject extends TeaModel {
        /**
         * <p>The risk result. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Low risk.</li>
         * <li><strong>1</strong>: High risk.</li>
         * <li><strong>2</strong>: Suspicious.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Result")
        public String result;

        /**
         * <p>The map of risk scores.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *  &quot;SuspectPSFace&quot;: &quot;0.9796&quot;,
         *  &quot;SuspectRemake&quot;: &quot;0.0000&quot;,
         *  &quot;SuspectDeepForgery&quot;: &quot;0.9500&quot;,
         *  &quot;SuspectAIGCFace&quot;: &quot;0.0001&quot;
         *  }</p>
         */
        @NameInMap("RiskScore")
        public java.util.Map<String, String> riskScore;

        /**
         * <p>The risk tags. Multiple tags are separated by commas (,). Valid values:</p>
         * <ul>
         * <li><strong>SuspectDeepForgery</strong>: Suspected deepfake.  </li>
         * <li><strong>SuspectPSFace</strong>: Suspected synthetic attack.  </li>
         * <li><strong>SuspectWarterMark</strong>: Suspected watermark.  </li>
         * <li><strong>SuspectTemple</strong>: Suspected template attack.  </li>
         * <li><strong>SuspectAIGCFace</strong>: Suspected AI-generated face.  </li>
         * <li><strong>SuspectRemake</strong>: Suspected recaptured face.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SuspectDeepForgery,SuspectWarterMark</p>
         */
        @NameInMap("RiskTag")
        public String riskTag;

        /**
         * <p>The unique identifier of the authentication request.</p>
         * 
         * <strong>example:</strong>
         * <p>hksb7ba1b28130d24e015d69********</p>
         */
        @NameInMap("TransactionId")
        public String transactionId;

        public static DeepfakeDetectIntlResponseBodyResultObject build(java.util.Map<String, ?> map) throws Exception {
            DeepfakeDetectIntlResponseBodyResultObject self = new DeepfakeDetectIntlResponseBodyResultObject();
            return TeaModel.build(map, self);
        }

        public DeepfakeDetectIntlResponseBodyResultObject setResult(String result) {
            this.result = result;
            return this;
        }
        public String getResult() {
            return this.result;
        }

        public DeepfakeDetectIntlResponseBodyResultObject setRiskScore(java.util.Map<String, String> riskScore) {
            this.riskScore = riskScore;
            return this;
        }
        public java.util.Map<String, String> getRiskScore() {
            return this.riskScore;
        }

        public DeepfakeDetectIntlResponseBodyResultObject setRiskTag(String riskTag) {
            this.riskTag = riskTag;
            return this;
        }
        public String getRiskTag() {
            return this.riskTag;
        }

        public DeepfakeDetectIntlResponseBodyResultObject setTransactionId(String transactionId) {
            this.transactionId = transactionId;
            return this;
        }
        public String getTransactionId() {
            return this.transactionId;
        }

    }

}
