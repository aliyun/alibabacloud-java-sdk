// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth_intl20220809.models;

import com.aliyun.tea.*;

public class FaceAttributeCheckResponseBody extends TeaModel {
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
     * <p>86C40EC3-5940-5F47-995C-BFE90B70E540</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The returned result.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;SubCode&quot;: &quot;200&quot;, &quot;FaceAttributeInfo&quot;: &quot;***&quot;, &quot;Passed&quot;: &quot;Y&quot;}</p>
     */
    @NameInMap("Result")
    public FaceAttributeCheckResponseBodyResult result;

    public static FaceAttributeCheckResponseBody build(java.util.Map<String, ?> map) throws Exception {
        FaceAttributeCheckResponseBody self = new FaceAttributeCheckResponseBody();
        return TeaModel.build(map, self);
    }

    public FaceAttributeCheckResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public FaceAttributeCheckResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public FaceAttributeCheckResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public FaceAttributeCheckResponseBody setResult(FaceAttributeCheckResponseBodyResult result) {
        this.result = result;
        return this;
    }
    public FaceAttributeCheckResponseBodyResult getResult() {
        return this.result;
    }

    public static class FaceAttributeCheckResponseBodyResult extends TeaModel {
        /**
         * <p>Detects the facial attributes of the primary face in the input image. The primary face is the one closest to the camera, with the largest facial area, and in clear focus. The detection result is returned as a string for downstream decision-making.</p>
         * <p>The returned fields are defined as follows:</p>
         * <p><strong>gender</strong>: the gender of the primary person. A value of 1 indicates male, and a value of 0 indicates female.</p>
         * <p><strong>glasses</strong>: whether the primary person is wearing glasses. A value of 1 indicates that glasses are detected, and a value of 0 indicates that no glasses are detected.</p>
         * <p><strong>hat</strong>: whether the primary person is wearing a hat, including scenarios with headscarves or veils. A value of 1 indicates that a hat is detected, and a value of 0 indicates that no hat is detected.</p>
         * <p><strong>mask</strong>: whether the primary person is wearing a mask. A value of 1 indicates that a mask is detected, and a value of 0 indicates that no mask is detected.</p>
         * <p><strong>tattoo</strong>: whether the primary person has visible tattoos. A value of 1 indicates that visible tattoos are detected, and a value of 0 indicates that no visible tattoos are detected.</p>
         * <p><strong>smoking</strong>: whether the primary person is smoking. A value of 1 indicates that smoking is detected, and a value of 0 indicates that no smoking is detected.</p>
         * <p><strong>others</strong>: whether other people appear in the image besides the primary person. A value of 1 indicates that other people are detected, and a value of 0 indicates that no other people are detected.</p>
         * <p><strong>env</strong>: the environment where the primary person is located, such as an office, factory, hospital, or inside a vehicle. Valid values: office, hospital, factory, vehical, and other.</p>
         * <p><strong>expression</strong>: whether the primary person has an exaggerated expression, which refers to a strong facial expression that is significantly different from a natural or calm state. A value of 1 indicates that an exaggerated expression is detected, and a value of 0 indicates that no exaggerated expression is detected.</p>
         * <p><strong>age</strong>: the actual age in years of the primary person.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *         gender: 1
         *         glasses: 0
         *         hat: 1
         *         mask: 1
         *         tattoo: 0
         *         smoking: 0
         *         others: 1
         *         env：office
         *         expression：1
         *         age：16
         * }</p>
         */
        @NameInMap("FaceAttributeInfo")
        public String faceAttributeInfo;

        /**
         * <p>Indicates whether the authentication passed. Valid values:</p>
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
         * <p>hk573be80f944d95ac812e0*******a8</p>
         */
        @NameInMap("TransactionId")
        public String transactionId;

        public static FaceAttributeCheckResponseBodyResult build(java.util.Map<String, ?> map) throws Exception {
            FaceAttributeCheckResponseBodyResult self = new FaceAttributeCheckResponseBodyResult();
            return TeaModel.build(map, self);
        }

        public FaceAttributeCheckResponseBodyResult setFaceAttributeInfo(String faceAttributeInfo) {
            this.faceAttributeInfo = faceAttributeInfo;
            return this;
        }
        public String getFaceAttributeInfo() {
            return this.faceAttributeInfo;
        }

        public FaceAttributeCheckResponseBodyResult setPassed(String passed) {
            this.passed = passed;
            return this;
        }
        public String getPassed() {
            return this.passed;
        }

        public FaceAttributeCheckResponseBodyResult setSubCode(String subCode) {
            this.subCode = subCode;
            return this;
        }
        public String getSubCode() {
            return this.subCode;
        }

        public FaceAttributeCheckResponseBodyResult setTransactionId(String transactionId) {
            this.transactionId = transactionId;
            return this;
        }
        public String getTransactionId() {
            return this.transactionId;
        }

    }

}
