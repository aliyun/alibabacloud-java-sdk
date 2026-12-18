// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bmed20261215.models;

import com.aliyun.tea.*;

public class OpenServiceResponseBody extends TeaModel {
    /**
     * <p>业务 Access Key ID。调用本版本 OpenAPI 无需使用。仅在满足自助开通凭据交付条件时返回。</p>
     * 
     * <strong>example:</strong>
     * <p>&lt;业务 Access Key ID&gt;</p>
     */
    @NameInMap("accessKey")
    public String accessKey;

    /**
     * <p>关联本次开通申请的订单 ID，存在时返回。</p>
     * 
     * <strong>example:</strong>
     * <p>2000000000000001</p>
     */
    @NameInMap("orderId")
    public String orderId;

    /**
     * <p>业务接入密钥。请安全保存，切勿发给他人或写入日志。仅在满足自助开通凭据交付条件时返回。</p>
     * 
     * <strong>example:</strong>
     * <p>&lt;业务签名密钥&gt;</p>
     */
    @NameInMap("secretKey")
    public String secretKey;

    /**
     * <p>服务实例 ID</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("spInstanceId")
    public String spInstanceId;

    /**
     * <p>调用成功时返回。OPENING 表示已受理，ALREADY_OPENED 表示已开通。请参见正文的状态说明。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>OPENING</p>
     */
    @NameInMap("status")
    public String status;

    public static OpenServiceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        OpenServiceResponseBody self = new OpenServiceResponseBody();
        return TeaModel.build(map, self);
    }

    public OpenServiceResponseBody setAccessKey(String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    public String getAccessKey() {
        return this.accessKey;
    }

    public OpenServiceResponseBody setOrderId(String orderId) {
        this.orderId = orderId;
        return this;
    }
    public String getOrderId() {
        return this.orderId;
    }

    public OpenServiceResponseBody setSecretKey(String secretKey) {
        this.secretKey = secretKey;
        return this;
    }
    public String getSecretKey() {
        return this.secretKey;
    }

    public OpenServiceResponseBody setSpInstanceId(String spInstanceId) {
        this.spInstanceId = spInstanceId;
        return this;
    }
    public String getSpInstanceId() {
        return this.spInstanceId;
    }

    public OpenServiceResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
