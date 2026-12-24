// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class PrepayResource extends TeaModel {
    /**
     * <p>The ID of the data catalog.</p>
     * 
     * <strong>example:</strong>
     * <p>clg-xxxx</p>
     */
    @NameInMap("catalogId")
    public String catalogId;

    /**
     * <p>The name of the data catalog.</p>
     * 
     * <strong>example:</strong>
     * <p>test_catalog</p>
     */
    @NameInMap("catalogName")
    public String catalogName;

    /**
     * <p>The current number of subscription CUs.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("cu")
    public Integer cu;

    /**
     * <p>The expiration time of the subscription.</p>
     * 
     * <strong>example:</strong>
     * <p>1769356800000</p>
     */
    @NameInMap("expireTime")
    public Long expireTime;

    /**
     * <p>The purchase time of the subscription.</p>
     * 
     * <strong>example:</strong>
     * <p>1764070447351</p>
     */
    @NameInMap("gmtCreate")
    public Long gmtCreate;

    /**
     * <p>The instance ID of the subscription compute resource.</p>
     * 
     * <strong>example:</strong>
     * <p>dlf-cu-quota-xxxx</p>
     */
    @NameInMap("instanceId")
    public String instanceId;

    /**
     * <p>The status of the subscription compute resource.</p>
     * 
     * <strong>example:</strong>
     * <p>RUNNING
     * UPGRADING
     * CEASED
     * RELEASED</p>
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
