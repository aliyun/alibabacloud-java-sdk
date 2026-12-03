// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dypnsapi20170525.models;

import com.aliyun.tea.*;

public class VerifyMobileResponseBody extends TeaModel {
    /**
     * <p>The status code.</p>
     * <ul>
     * <li><p>A value of OK indicates that the request is successful.</p>
     * </li>
     * <li><p>For other error codes, see <a href="https://help.aliyun.com/document_detail/85198.html">Server API return codes</a>.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The struct.</p>
     */
    @NameInMap("GateVerifyResultDTO")
    public VerifyMobileResponseBodyGateVerifyResultDTO gateVerifyResultDTO;

    /**
     * <p>The description of the status code.</p>
     * 
     * <strong>example:</strong>
     * <p>The request is successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>8906582E-6722</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static VerifyMobileResponseBody build(java.util.Map<String, ?> map) throws Exception {
        VerifyMobileResponseBody self = new VerifyMobileResponseBody();
        return TeaModel.build(map, self);
    }

    public VerifyMobileResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public VerifyMobileResponseBody setGateVerifyResultDTO(VerifyMobileResponseBodyGateVerifyResultDTO gateVerifyResultDTO) {
        this.gateVerifyResultDTO = gateVerifyResultDTO;
        return this;
    }
    public VerifyMobileResponseBodyGateVerifyResultDTO getGateVerifyResultDTO() {
        return this.gateVerifyResultDTO;
    }

    public VerifyMobileResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public VerifyMobileResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class VerifyMobileResponseBodyGateVerifyResultDTO extends TeaModel {
        /**
         * <p>The serial number.</p>
         * 
         * <strong>example:</strong>
         * <p>121343241</p>
         */
        @NameInMap("VerifyId")
        public String verifyId;

        /**
         * <p>The verification result. Valid values:</p>
         * <ul>
         * <li><p><strong>PASS</strong>: Consistent.</p>
         * </li>
         * <li><p><strong>REJECT</strong>: Inconsistent.</p>
         * </li>
         * <li><p><strong>UNKNOWN</strong>: Unable to determine.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PASS</p>
         */
        @NameInMap("VerifyResult")
        public String verifyResult;

        public static VerifyMobileResponseBodyGateVerifyResultDTO build(java.util.Map<String, ?> map) throws Exception {
            VerifyMobileResponseBodyGateVerifyResultDTO self = new VerifyMobileResponseBodyGateVerifyResultDTO();
            return TeaModel.build(map, self);
        }

        public VerifyMobileResponseBodyGateVerifyResultDTO setVerifyId(String verifyId) {
            this.verifyId = verifyId;
            return this;
        }
        public String getVerifyId() {
            return this.verifyId;
        }

        public VerifyMobileResponseBodyGateVerifyResultDTO setVerifyResult(String verifyResult) {
            this.verifyResult = verifyResult;
            return this;
        }
        public String getVerifyResult() {
            return this.verifyResult;
        }

    }

}
