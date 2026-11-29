// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261127.models;

import com.aliyun.tea.*;

public class OpenServiceHeaders extends TeaModel {
    @NameInMap("commonHeaders")
    public java.util.Map<String, String> commonHeaders;

    /**
     * <p>旧版租户签名使用的接入 AK。预发自助开通和探测时省略。</p>
     * 
     * <strong>example:</strong>
     * <p>your-gateway-access-key</p>
     */
    @NameInMap("X-GW-Access")
    public String xGWAccess;

    /**
     * <p>旧版租户签名使用的请求随机串，每次请求重新生成。预发自助开通和探测时省略。</p>
     * 
     * <strong>example:</strong>
     * <p>cbe5a839-2a4e-4992-a621-10f1ba894cd8</p>
     */
    @NameInMap("X-GW-Nonce")
    public String xGWNonce;

    /**
     * <p>旧版租户签名使用的 HMAC-SHA256 签名，64 位小写十六进制。预发自助开通和探测时省略。</p>
     * 
     * <strong>example:</strong>
     * <p>&lt;64位小写十六进制签名&gt;</p>
     */
    @NameInMap("X-GW-Signature")
    public String xGWSignature;

    /**
     * <p>旧版租户签名使用的 Unix 毫秒时间戳。预发自助开通和探测时省略。</p>
     * 
     * <strong>example:</strong>
     * <p>1800000000000</p>
     */
    @NameInMap("X-GW-Timestamp")
    public String xGWTimestamp;

    /**
     * <p>必填的客户请求关联号，恰好一个，匹配 [A-Za-z0-9._:-]{1,128}；不能使用 gw-ingress- 保留前缀。仅用于关联本次调用，不是订单号或幂等令牌。</p>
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
