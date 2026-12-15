// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class AppServiceProfile extends TeaModel {
    /**
     * <p>The business ID.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20250801003834000003</p>
     */
    @NameInMap("BizId")
    public String bizId;

    /**
     * <p>The delivery version recorded when the design service is ordered, such as V1.0 or V2.0. Subsequent changes to the site version do not change the original order record. Existing service orders that do not have this field recorded may not be returned.</p>
     * 
     * <strong>example:</strong>
     * <p>V2.0</p>
     */
    @NameInMap("DesignDeliveryVersion")
    public String designDeliveryVersion;

    /**
     * <p>The design type.</p>
     * 
     * <strong>example:</strong>
     * <p>Language_Pack</p>
     */
    @NameInMap("DesignType")
    public String designType;

    /**
     * <p>The design type description.</p>
     * 
     * <strong>example:</strong>
     * <p>Language pack</p>
     */
    @NameInMap("DesignTypeText")
    public String designTypeText;

    /**
     * <p>The Lingxiao instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>lx-1</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The order ID.</p>
     * 
     * <strong>example:</strong>
     * <p>256146659280026</p>
     */
    @NameInMap("OrderId")
    public String orderId;

    /**
     * <p>The service specification.</p>
     * 
     * <strong>example:</strong>
     * <p>8</p>
     */
    @NameInMap("ServiceSpec")
    public String serviceSpec;

    /**
     * <p>The service specification description.</p>
     * 
     * <strong>example:</strong>
     * <p>Basic edition</p>
     */
    @NameInMap("ServiceSpecText")
    public String serviceSpecText;

    public static AppServiceProfile build(java.util.Map<String, ?> map) throws Exception {
        AppServiceProfile self = new AppServiceProfile();
        return TeaModel.build(map, self);
    }

    public AppServiceProfile setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public AppServiceProfile setDesignDeliveryVersion(String designDeliveryVersion) {
        this.designDeliveryVersion = designDeliveryVersion;
        return this;
    }
    public String getDesignDeliveryVersion() {
        return this.designDeliveryVersion;
    }

    public AppServiceProfile setDesignType(String designType) {
        this.designType = designType;
        return this;
    }
    public String getDesignType() {
        return this.designType;
    }

    public AppServiceProfile setDesignTypeText(String designTypeText) {
        this.designTypeText = designTypeText;
        return this;
    }
    public String getDesignTypeText() {
        return this.designTypeText;
    }

    public AppServiceProfile setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public AppServiceProfile setOrderId(String orderId) {
        this.orderId = orderId;
        return this;
    }
    public String getOrderId() {
        return this.orderId;
    }

    public AppServiceProfile setServiceSpec(String serviceSpec) {
        this.serviceSpec = serviceSpec;
        return this;
    }
    public String getServiceSpec() {
        return this.serviceSpec;
    }

    public AppServiceProfile setServiceSpecText(String serviceSpecText) {
        this.serviceSpecText = serviceSpecText;
        return this;
    }
    public String getServiceSpecText() {
        return this.serviceSpecText;
    }

}
