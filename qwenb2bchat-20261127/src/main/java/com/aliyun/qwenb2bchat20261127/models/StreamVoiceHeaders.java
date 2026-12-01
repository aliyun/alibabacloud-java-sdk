// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261127.models;

import com.aliyun.tea.*;

public class StreamVoiceHeaders extends TeaModel {
    @NameInMap("commonHeaders")
    public java.util.Map<String, String> commonHeaders;

    /**
     * <p>The required business gateway AccessKey ID for the handshake. Used to identify the tenant and credentials. Its purpose differs from the Alibaba Cloud API AccessKey ID. The business gateway AccessKey Secret is used only on the client side to calculate the signature and is not sent.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>your-gateway-access-key</p>
     */
    @NameInMap("X-GW-Access")
    public String xGWAccess;

    /**
     * <p>Required for the handshake. A one-time random string. The original value participates in the business signature. Regenerate for each reconnection. The original handshake signature cannot be replayed.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>52dfc129-d1be-49c9-9e14-09590d878b2a</p>
     */
    @NameInMap("X-GW-Nonce")
    public String xGWNonce;

    /**
     * <p>Optional. Pass aliyun-roa for the current public lower camel case field protocol. When omitted, the legacy compatible protocol with different field naming is used. The selection made during the handshake applies to the current connection and cannot be switched in subsequent frames. This header does not participate in X-GW signing.</p>
     * 
     * <strong>example:</strong>
     * <p>aliyun-roa</p>
     */
    @NameInMap("X-GW-Protocol")
    public String xGWProtocol;

    /**
     * <p>Required for the handshake. A 64-character lowercase hexadecimal HMAC-SHA256 signature. The string to sign consists of GET, the actual path, the canonicalized actual query, the SHA-256 lowercase digest of the empty request body, the timestamp, and the nonce, joined by line breaks. Sign the UTF-8 bytes of the string to sign using the business gateway AccessKey Secret. The Alibaba Cloud API signature is generated separately.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0000000000000000000000000000000000000000000000000000000000000000</p>
     */
    @NameInMap("X-GW-Signature")
    public String xGWSignature;

    /**
     * <p>Required for the handshake. The numeric string of the current Unix millisecond timestamp. The original value participates in the business signature. Re-sign after updating for each reconnection.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1800000000000</p>
     */
    @NameInMap("X-GW-Timestamp")
    public String xGWTimestamp;

    /**
     * <p>Optional connection-level correlation ID. When omitted, a server-side diagnostic ID is generated. When explicitly provided, only one 1-128 character [A-Za-z0-9._:-] string is allowed. The gw-ingress- prefix is reserved for the service. Returns HTTP 400 if the format is invalid or multiple values are provided. Use run-task.communication.requestId for the business request ID of each turn.</p>
     * 
     * <strong>example:</strong>
     * <p>voice-connection-001</p>
     */
    @NameInMap("X-Request-Id")
    public String xRequestId;

    public static StreamVoiceHeaders build(java.util.Map<String, ?> map) throws Exception {
        StreamVoiceHeaders self = new StreamVoiceHeaders();
        return TeaModel.build(map, self);
    }

    public StreamVoiceHeaders setCommonHeaders(java.util.Map<String, String> commonHeaders) {
        this.commonHeaders = commonHeaders;
        return this;
    }
    public java.util.Map<String, String> getCommonHeaders() {
        return this.commonHeaders;
    }

    public StreamVoiceHeaders setXGWAccess(String xGWAccess) {
        this.xGWAccess = xGWAccess;
        return this;
    }
    public String getXGWAccess() {
        return this.xGWAccess;
    }

    public StreamVoiceHeaders setXGWNonce(String xGWNonce) {
        this.xGWNonce = xGWNonce;
        return this;
    }
    public String getXGWNonce() {
        return this.xGWNonce;
    }

    public StreamVoiceHeaders setXGWProtocol(String xGWProtocol) {
        this.xGWProtocol = xGWProtocol;
        return this;
    }
    public String getXGWProtocol() {
        return this.xGWProtocol;
    }

    public StreamVoiceHeaders setXGWSignature(String xGWSignature) {
        this.xGWSignature = xGWSignature;
        return this;
    }
    public String getXGWSignature() {
        return this.xGWSignature;
    }

    public StreamVoiceHeaders setXGWTimestamp(String xGWTimestamp) {
        this.xGWTimestamp = xGWTimestamp;
        return this;
    }
    public String getXGWTimestamp() {
        return this.xGWTimestamp;
    }

    public StreamVoiceHeaders setXRequestId(String xRequestId) {
        this.xRequestId = xRequestId;
        return this;
    }
    public String getXRequestId() {
        return this.xRequestId;
    }

}
