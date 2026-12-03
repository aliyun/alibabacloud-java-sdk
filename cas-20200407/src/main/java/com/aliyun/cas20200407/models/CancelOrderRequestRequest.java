// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cas20200407.models;

import com.aliyun.tea.*;

public class CancelOrderRequestRequest extends TeaModel {
    /**
     * <p>The order ID.</p>
     * <blockquote>
     * <p>You can obtain this ID by calling <a href="https://help.aliyun.com/document_detail/455804.html">ListUserCertificateOrder</a>.</p>
     * </blockquote>
     * <p>OrderId is the certificate application order ID, not CertificateId. Only orders in the CHECKING state can be withdrawn. To obtain a withdrawable order, you must first create a certificate application by calling CreateCertificateForPackageRequest, which requires a purchased certificate resource plan.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123451222</p>
     */
    @NameInMap("OrderId")
    public Long orderId;

    public static CancelOrderRequestRequest build(java.util.Map<String, ?> map) throws Exception {
        CancelOrderRequestRequest self = new CancelOrderRequestRequest();
        return TeaModel.build(map, self);
    }

    public CancelOrderRequestRequest setOrderId(Long orderId) {
        this.orderId = orderId;
        return this;
    }
    public Long getOrderId() {
        return this.orderId;
    }

}
