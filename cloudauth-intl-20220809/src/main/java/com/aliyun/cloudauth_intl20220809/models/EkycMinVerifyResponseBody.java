// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth_intl20220809.models;

import com.aliyun.tea.*;

public class EkycMinVerifyResponseBody extends TeaModel {
    /**
     * <p>The response code.</p>
     * 
     * <strong>example:</strong>
     * <p>Success</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The response message.</p>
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
     * <p>86C40EC3-5940-5F47-995C-BFE90B70E540</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The response result.</p>
     */
    @NameInMap("Result")
    public EkycMinVerifyResponseBodyResult result;

    public static EkycMinVerifyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        EkycMinVerifyResponseBody self = new EkycMinVerifyResponseBody();
        return TeaModel.build(map, self);
    }

    public EkycMinVerifyResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public EkycMinVerifyResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public EkycMinVerifyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public EkycMinVerifyResponseBody setResult(EkycMinVerifyResponseBodyResult result) {
        this.result = result;
        return this;
    }
    public EkycMinVerifyResponseBodyResult getResult() {
        return this.result;
    }

    public static class EkycMinVerifyResponseBodyResult extends TeaModel {
        /**
         * <p>The face verification results in JSON string format.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;facePassed&quot;: &quot;Y&quot;,
         *   &quot;faceAttack&quot;: &quot;N&quot;,
         *   &quot;faceComparisonScore&quot;: 92.5,
         *   &quot;faceQuality&quot;: 85.2,
         *   &quot;faceOcclusion&quot;: &quot;N&quot;
         * }</p>
         */
        @NameInMap("ExtFaceInfo")
        public String extFaceInfo;

        /**
         * <p>The ID document OCR and anti-spoofing results in JSON string format.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;ocrIdPassed&quot;: &quot;Y&quot;,
         *   &quot;ocrIdInfoData&quot;: {
         *     &quot;01&quot;: {
         *       &quot;ocrIdPassed&quot;: &quot;Y&quot;,
         *       &quot;ocrIdInfo&quot;: {
         *         &quot;name&quot;: &quot;zhang*&quot;,
         *         &quot;id_number&quot;: &quot;11010119900101****&quot;
         *       },
         *       &quot;spoofInfo&quot;: {
         *         &quot;spoofResult&quot;: &quot;N&quot;,
         *         &quot;spoofType&quot;: []
         *       }
         *     }
         *   }
         * }</p>
         */
        @NameInMap("ExtIdInfo")
        public String extIdInfo;

        /**
         * <p>The verification details of the authoritative data source in JSON string format. This parameter is returned only when Authorize is set to T and the corresponding data source is actually called.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;authorityPassed&quot;: &quot;Y&quot;,
         *   &quot;authorityComparisonScore&quot;: 88.6
         * }</p>
         */
        @NameInMap("ExtSourceInfo")
        public String extSourceInfo;

        /**
         * <p>Indicates whether the authentication is passed. Valid values:</p>
         * <ul>
         * <li>Y: Passed.</li>
         * <li>N: Not passed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Y</p>
         */
        @NameInMap("Passed")
        public String passed;

        /**
         * <p>The description of the authentication result. For more information, see the description of Result.SubCode authentication result subcodes.</p>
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
         * <p>hk573be80f944d95ac812e0*******a8</p>
         */
        @NameInMap("TransactionId")
        public String transactionId;

        public static EkycMinVerifyResponseBodyResult build(java.util.Map<String, ?> map) throws Exception {
            EkycMinVerifyResponseBodyResult self = new EkycMinVerifyResponseBodyResult();
            return TeaModel.build(map, self);
        }

        public EkycMinVerifyResponseBodyResult setExtFaceInfo(String extFaceInfo) {
            this.extFaceInfo = extFaceInfo;
            return this;
        }
        public String getExtFaceInfo() {
            return this.extFaceInfo;
        }

        public EkycMinVerifyResponseBodyResult setExtIdInfo(String extIdInfo) {
            this.extIdInfo = extIdInfo;
            return this;
        }
        public String getExtIdInfo() {
            return this.extIdInfo;
        }

        public EkycMinVerifyResponseBodyResult setExtSourceInfo(String extSourceInfo) {
            this.extSourceInfo = extSourceInfo;
            return this;
        }
        public String getExtSourceInfo() {
            return this.extSourceInfo;
        }

        public EkycMinVerifyResponseBodyResult setPassed(String passed) {
            this.passed = passed;
            return this;
        }
        public String getPassed() {
            return this.passed;
        }

        public EkycMinVerifyResponseBodyResult setSubCode(String subCode) {
            this.subCode = subCode;
            return this;
        }
        public String getSubCode() {
            return this.subCode;
        }

        public EkycMinVerifyResponseBodyResult setTransactionId(String transactionId) {
            this.transactionId = transactionId;
            return this;
        }
        public String getTransactionId() {
            return this.transactionId;
        }

    }

}
