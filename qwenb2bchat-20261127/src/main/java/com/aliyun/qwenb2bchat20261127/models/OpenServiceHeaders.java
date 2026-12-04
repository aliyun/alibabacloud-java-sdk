// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261127.models;

import com.aliyun.tea.*;

public class OpenServiceHeaders extends TeaModel {
    @NameInMap("commonHeaders")
    public java.util.Map<String, String> commonHeaders;

    /**
     * <p>The access AK used for legacy tenant signatures. Omit this header during pre-release self-service activation and probing.</p>
     * 
     * <strong>example:</strong>
     * <p>your-gateway-access-key</p>
     */
    @NameInMap("X-GW-Access")
    public String xGWAccess;

    /**
     * <p>The request random string used for legacy tenant signatures, regenerated for each request. Omit this header during pre-release self-service activation and probing.</p>
     * 
     * <strong>example:</strong>
     * <p>cbe5a839-2a4e-4992-a621-10f1ba894cd8</p>
     */
    @NameInMap("X-GW-Nonce")
    public String xGWNonce;

    /**
     * <p>The HMAC-SHA256 signature used for legacy tenant signatures, represented as a 64-character lowercase hexadecimal string. Omit this header during pre-release self-service activation and probing.</p>
     * 
     * <strong>example:</strong>
     * <p>0000000000000000000000000000000000000000000000000000000000000000</p>
     */
    @NameInMap("X-GW-Signature")
    public String xGWSignature;

    /**
     * <p>The UNIX timestamp in milliseconds used for legacy tenant signatures. Omit this header during pre-release self-service activation and probing.</p>
     * 
     * <strong>example:</strong>
     * <p>1800000000000</p>
     */
    @NameInMap("X-GW-Timestamp")
    public String xGWTimestamp;

    /**
     * <p>The required customer request correlation ID. Exactly one value is allowed, matching <code>[A-Za-z0-9._:-]{1,128}</code>. The server-reserved prefix <code>gw-ingress-</code> cannot be used. It is used only to correlate this call, and is not an order ID or an idempotency token.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>open-service-001</p>
     */
    @NameInMap("X-Request-Id")
    public String xRequestId;

    public static OpenServiceHeaders build(java.util.Map<String, ?> map) throws Exception {
        OpenServiceHeaders self = new OpenServiceHeaders();
        return TeaModel.build(map, self);
    }

    public OpenServiceHeaders setCommonHeaders(java.util.Map<String, String> commonHeaders) {
        this.commonHeaders = commonHeaders;
        return this;
    }
    public java.util.Map<String, String> getCommonHeaders() {
        return this.commonHeaders;
    }

    public OpenServiceHeaders setXGWAccess(String xGWAccess) {
        this.xGWAccess = xGWAccess;
        return this;
    }
    public String getXGWAccess() {
        return this.xGWAccess;
    }

    public OpenServiceHeaders setXGWNonce(String xGWNonce) {
        this.xGWNonce = xGWNonce;
        return this;
    }
    public String getXGWNonce() {
        return this.xGWNonce;
    }

    public OpenServiceHeaders setXGWSignature(String xGWSignature) {
        this.xGWSignature = xGWSignature;
        return this;
    }
    public String getXGWSignature() {
        return this.xGWSignature;
    }

    public OpenServiceHeaders setXGWTimestamp(String xGWTimestamp) {
        this.xGWTimestamp = xGWTimestamp;
        return this;
    }
    public String getXGWTimestamp() {
        return this.xGWTimestamp;
    }

    public OpenServiceHeaders setXRequestId(String xRequestId) {
        this.xRequestId = xRequestId;
        return this;
    }
    public String getXRequestId() {
        return this.xRequestId;
    }

}
