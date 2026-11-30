// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class AppOpenAckRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("Ack")
    public String ack;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("AppName")
    public String appName;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("AsyncMethod")
    public String asyncMethod;

    @NameInMap("Region")
    public String region;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("ServiceId")
    public String serviceId;

    public static AppOpenAckRequest build(java.util.Map<String, ?> map) throws Exception {
        AppOpenAckRequest self = new AppOpenAckRequest();
        return TeaModel.build(map, self);
    }

    public AppOpenAckRequest setAck(String ack) {
        this.ack = ack;
        return this;
    }
    public String getAck() {
        return this.ack;
    }

    public AppOpenAckRequest setAppName(String appName) {
        this.appName = appName;
        return this;
    }
    public String getAppName() {
        return this.appName;
    }

    public AppOpenAckRequest setAsyncMethod(String asyncMethod) {
        this.asyncMethod = asyncMethod;
        return this;
    }
    public String getAsyncMethod() {
        return this.asyncMethod;
    }

    public AppOpenAckRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public AppOpenAckRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public AppOpenAckRequest setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }
    public String getServiceId() {
        return this.serviceId;
    }

}
