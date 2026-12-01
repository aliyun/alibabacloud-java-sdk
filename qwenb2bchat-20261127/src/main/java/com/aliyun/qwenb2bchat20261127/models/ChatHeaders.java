// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261127.models;

import com.aliyun.tea.*;

public class ChatHeaders extends TeaModel {
    @NameInMap("commonHeaders")
    public java.util.Map<String, String> commonHeaders;

    /**
     * <p>Optional. You can pass application/json for a complete JSON response or text/event-stream for SSE. The client must specify the response format by using the boolean parameter params.responseStreaming in the body.</p>
     * 
     * <strong>example:</strong>
     * <p>application/json</p>
     */
    @NameInMap("Accept")
    public String accept;

    /**
     * <p>Optional. A value of enable indicates SSE. For each request, you must explicitly specify the boolean parameter params.responseStreaming in the body. This header does not replace X-GW-Protocol or the X-GW signature.</p>
     * 
     * <strong>example:</strong>
     * <p>enable</p>
     */
    @NameInMap("X-DashScope-SSE")
    public String xDashScopeSSE;

    /**
     * <p>Required. The business gateway AK issued by the service provider, which is used to identify the tenant and business credentials. It is not the Alibaba Cloud AK used for POP authentication. Pass only one non-empty value each time. The business SK is used only on the client side to calculate the signature and is not sent with the request.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example-gateway-access</p>
     */
    @NameInMap("X-GW-Access")
    public String xGWAccess;

    /**
     * <p>Required. A unique and non-empty random string for each attempt, such as a UUID. Old signatures cannot be replayed. Regenerate the nonce, timestamp, and signature for retries.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>c093adf9-287a-4684-982a-1aea5a248c2e</p>
     */
    @NameInMap("X-GW-Nonce")
    public String xGWNonce;

    /**
     * <p>For lower camel case requests and responses in this document, you must explicitly pass aliyun-roa, and pass it only once. If omitted, the legacy protocol is selected, and you cannot directly copy the lower camel case body. This header does not participate in the business HMAC and does not replace POP authentication or X-GW-* business signatures.</p>
     * 
     * <strong>example:</strong>
     * <p>aliyun-roa</p>
     */
    @NameInMap("X-GW-Protocol")
    public String xGWProtocol;

    /**
     * <p>Required. A 64-character lowercase hexadecimal HMAC-SHA256 signature calculated by using the business gateway SK. The six segments are concatenated with line feeds without a trailing line feed: METHOD, PATH, CANONICAL_QUERY, BODY_SHA256_HEX, TIMESTAMP, and NONCE. The original query string is split by &amp;, empty items are removed, and the items are sorted in lexicographical order without decoding or re-encoding. The body is digested based on the actual UTF-8 bytes sent. For specific dual-signature examples, see the API operation description.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0000000000000000000000000000000000000000000000000000000000000000</p>
     */
    @NameInMap("X-GW-Signature")
    public String xGWSignature;

    /**
     * <p>Required. A numeric string representing the current Unix millisecond timestamp. The valid time window depends on the credential configuration. The signature canonical string uses the exact same string as this header. Regenerate the timestamp, nonce, and signature for each retry.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1794787200000</p>
     */
    @NameInMap("X-GW-Timestamp")
    public String xGWTimestamp;

    /**
     * <p>Required. Exactly one value is allowed, and it must be exactly the same as communication.requestId. The format is [A-Za-z0-9._:-]{1,128}. The reserved prefix gw-ingress- is not allowed. Example: chat-20261118-001. This is a business correlation ID and does not guarantee that a repeated request is executed only once.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>req-example-001</p>
     */
    @NameInMap("X-Request-Id")
    public String xRequestId;

    public static ChatHeaders build(java.util.Map<String, ?> map) throws Exception {
        ChatHeaders self = new ChatHeaders();
        return TeaModel.build(map, self);
    }

    public ChatHeaders setCommonHeaders(java.util.Map<String, String> commonHeaders) {
        this.commonHeaders = commonHeaders;
        return this;
    }
    public java.util.Map<String, String> getCommonHeaders() {
        return this.commonHeaders;
    }

    public ChatHeaders setAccept(String accept) {
        this.accept = accept;
        return this;
    }
    public String getAccept() {
        return this.accept;
    }

    public ChatHeaders setXDashScopeSSE(String xDashScopeSSE) {
        this.xDashScopeSSE = xDashScopeSSE;
        return this;
    }
    public String getXDashScopeSSE() {
        return this.xDashScopeSSE;
    }

    public ChatHeaders setXGWAccess(String xGWAccess) {
        this.xGWAccess = xGWAccess;
        return this;
    }
    public String getXGWAccess() {
        return this.xGWAccess;
    }

    public ChatHeaders setXGWNonce(String xGWNonce) {
        this.xGWNonce = xGWNonce;
        return this;
    }
    public String getXGWNonce() {
        return this.xGWNonce;
    }

    public ChatHeaders setXGWProtocol(String xGWProtocol) {
        this.xGWProtocol = xGWProtocol;
        return this;
    }
    public String getXGWProtocol() {
        return this.xGWProtocol;
    }

    public ChatHeaders setXGWSignature(String xGWSignature) {
        this.xGWSignature = xGWSignature;
        return this;
    }
    public String getXGWSignature() {
        return this.xGWSignature;
    }

    public ChatHeaders setXGWTimestamp(String xGWTimestamp) {
        this.xGWTimestamp = xGWTimestamp;
        return this;
    }
    public String getXGWTimestamp() {
        return this.xGWTimestamp;
    }

    public ChatHeaders setXRequestId(String xRequestId) {
        this.xRequestId = xRequestId;
        return this;
    }
    public String getXRequestId() {
        return this.xRequestId;
    }

}
