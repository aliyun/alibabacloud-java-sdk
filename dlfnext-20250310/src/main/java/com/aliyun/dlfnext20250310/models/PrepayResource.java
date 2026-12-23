// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class PrepayResource extends TeaModel {
    /**
     * <p>The catalog ID.</p>
     */
    @NameInMap("catalogId")
    public String catalogId;

    /**
     * <p>The catalog name.</p>
     */
    @NameInMap("catalogName")
    public String catalogName;

    /**
     * <p>The number of CUs.</p>
     */
    @NameInMap("cu")
    public Integer cu;

    /**
     * <p>The time when the subscription expires.</p>
     */
    @NameInMap("expireTime")
    public Long expireTime;

    /**
     * <p>The time when the resources are purchased.</p>
     */
    @NameInMap("gmtCreate")
    public Long gmtCreate;

    /**
     * <p>The instance ID of computing resource.</p>
     */
    @NameInMap("instanceId")
    public String instanceId;

    /**
     * <p>The status of the computing resource.</p>
     */
    @NameInMap("instanceStatus")
    public String instanceStatus;

    public static PrepayResource build(java.util.Map<String, ?> map) throws Exception {
        PrepayResource self = new PrepayResource();
        return TeaModel.build(map, self);
    }

    public PrepayResource setCatalogId(String catalogId) {
        this.catalogId = catalogId;
        return this;
    }
    public String getCatalogId() {
        return this.catalogId;
    }

    public PrepayResource setCatalogName(String catalogName) {
        this.catalogName = catalogName;
        return this;
    }
    public String getCatalogName() {
        return this.catalogName;
    }

    public PrepayResource setCu(Integer cu) {
        this.cu = cu;
        return this;
    }
    public Integer getCu() {
        return this.cu;
    }

    public PrepayResource setExpireTime(Long expireTime) {
        this.expireTime = expireTime;
        return this;
    }
    public Long getExpireTime() {
        return this.expireTime;
    }

    public PrepayResource setGmtCreate(Long gmtCreate) {
        this.gmtCreate = gmtCreate;
        return this;
    }
    public Long getGmtCreate() {
        return this.gmtCreate;
    }

    public PrepayResource setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public PrepayResource setInstanceStatus(String instanceStatus) {
        this.instanceStatus = instanceStatus;
        return this;
    }
    public String getInstanceStatus() {
        return this.instanceStatus;
    }

}
