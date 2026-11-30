// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth20190307.models;

import com.aliyun.tea.*;

public class BankMetaVerifyResponseBody extends TeaModel {
    /**
     * <p>The return code. A value of 200 indicates success, and other values indicate failure.</p>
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
     * <p>473469C7-A***B-A3DC0DE3C83E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The returned result information.</p>
     */
    @NameInMap("ResultObject")
    public BankMetaVerifyResponseBodyResultObject resultObject;

    public static BankMetaVerifyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        BankMetaVerifyResponseBody self = new BankMetaVerifyResponseBody();
        return TeaModel.build(map, self);
    }

    public BankMetaVerifyResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public BankMetaVerifyResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public BankMetaVerifyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public BankMetaVerifyResponseBody setResultObject(BankMetaVerifyResponseBodyResultObject resultObject) {
        this.resultObject = resultObject;
        return this;
    }
    public BankMetaVerifyResponseBodyResultObject getResultObject() {
        return this.resultObject;
    }

    public static class BankMetaVerifyResponseBodyResultObject extends TeaModel {
        /**
         * <p>The verification result. Valid values:</p>
         * <ul>
         * <li>1: The verification is consistent. You are billed for this result.</li>
         * <li>2: The verification is inconsistent. You are billed for this result.</li>
         * <li>3: No record is found. You are not billed for this result.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("BizCode")
        public String bizCode;

        /**
         * <p>The verification details. Valid values:</p>
         * <ul>
         * <li><strong>101</strong>: The verification is passed.</li>
         * <li><strong>201</strong>: The authentication information is inconsistent. The cardholder information is incorrect.</li>
         * <li><strong>202</strong>: The authentication information is inconsistent. The bank card is not enabled for authenticated payment.</li>
         * <li><strong>203</strong>: The authentication information is inconsistent. The bank card has expired.</li>
         * <li><strong>204</strong>: The authentication information is inconsistent. The bank card is restricted.</li>
         * <li><strong>205</strong>: The authentication information is inconsistent. The bank card has been confiscated.</li>
         * <li><strong>206</strong>: The authentication information is inconsistent. The bank card is invalid.</li>
         * <li><strong>207</strong>: The authentication information is inconsistent. The bank card has no corresponding issuing bank.</li>
         * <li><strong>208</strong>: The authentication information is inconsistent. The bank card is not initialized or is a dormant card.</li>
         * <li><strong>209</strong>: The authentication information is inconsistent. The bank card is a fraudulent or captured card.</li>
         * <li><strong>210</strong>: The authentication information is inconsistent. The bank card has been reported as lost.</li>
         * <li><strong>211</strong>: The authentication information is inconsistent. The number of incorrect password attempts has exceeded the limit.</li>
         * <li><strong>212</strong>: The authentication information is inconsistent. The issuing bank does not support this transaction.</li>
         * <li><strong>213</strong>: The authentication information is inconsistent. The card status is abnormal or the card is invalid.</li>
         * <li><strong>214</strong>: The authentication information is inconsistent. No mobile phone number is reserved.</li>
         * <li><strong>215</strong>: The authentication information is inconsistent. The entered password, expiration date, or CVN2 is incorrect.</li>
         * <li><strong>216</strong>: The authentication information is inconsistent. Other card exceptions occurred.</li>
         * <li><strong>301</strong>: The verification cannot be performed. The bank card does not support this service.</li>
         * <li><strong>302</strong>: The verification cannot be performed. The verification failed or the bank rejected the verification. Contact the issuing bank.</li>
         * <li><strong>303</strong>: The verification cannot be performed. The bank card does not support mobile phone number verification.</li>
         * <li><strong>304</strong>: The verification cannot be performed. The bank card number is incorrect.</li>
         * <li><strong>305</strong>: The verification cannot be performed. Other reasons.</li>
         * <li><strong>306</strong>: The verification cannot be performed. The number of verification attempts has exceeded the limit.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>101</p>
         */
        @NameInMap("SubCode")
        public String subCode;

        public static BankMetaVerifyResponseBodyResultObject build(java.util.Map<String, ?> map) throws Exception {
            BankMetaVerifyResponseBodyResultObject self = new BankMetaVerifyResponseBodyResultObject();
            return TeaModel.build(map, self);
        }

        public BankMetaVerifyResponseBodyResultObject setBizCode(String bizCode) {
            this.bizCode = bizCode;
            return this;
        }
        public String getBizCode() {
            return this.bizCode;
        }

        public BankMetaVerifyResponseBodyResultObject setSubCode(String subCode) {
            this.subCode = subCode;
            return this;
        }
        public String getSubCode() {
            return this.subCode;
        }

    }

}
