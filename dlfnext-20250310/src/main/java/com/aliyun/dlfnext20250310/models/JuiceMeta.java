// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class JuiceMeta extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>clg-paimon-0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("catalogId")
    public String catalogId;

    /**
     * <strong>example:</strong>
     * <p>shared training data</p>
     */
    @NameInMap("comment")
    public String comment;

    /**
     * <strong>example:</strong>
     * <p>1704067200000</p>
     */
    @NameInMap("createdAt")
    public Long createdAt;

    /**
     * <strong>example:</strong>
     * <p>oss://example-bucket/db-0123.db/obj_tbl-0123</p>
     */
    @NameInMap("location")
    public String location;

    /**
     * <strong>example:</strong>
     * <p>dlf://example.com:12345/example-volume</p>
     */
    @NameInMap("metaAddress")
    public String metaAddress;

    /**
     * <strong>example:</strong>
     * <p>fs1</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <strong>example:</strong>
     * <p>RUNNING</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <strong>example:</strong>
     * <p>vpc-bp1example</p>
     */
    @NameInMap("vpcId")
    public String vpcId;

    /**
     * <strong>example:</strong>
     * <p>vsw-bp1example</p>
     */
    @NameInMap("vswitchId")
    public String vswitchId;

    /**
     * <strong>example:</strong>
     * <p>cn-hangzhou-j</p>
     */
    @NameInMap("zoneId")
    public String zoneId;

    public static JuiceMeta build(java.util.Map<String, ?> map) throws Exception {
        JuiceMeta self = new JuiceMeta();
        return TeaModel.build(map, self);
    }

    public JuiceMeta setCatalogId(String catalogId) {
        this.catalogId = catalogId;
        return this;
    }
    public String getCatalogId() {
        return this.catalogId;
    }

    public JuiceMeta setComment(String comment) {
        this.comment = comment;
        return this;
    }
    public String getComment() {
        return this.comment;
    }

    public JuiceMeta setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public Long getCreatedAt() {
        return this.createdAt;
    }

    public JuiceMeta setLocation(String location) {
        this.location = location;
        return this;
    }
    public String getLocation() {
        return this.location;
    }

    public JuiceMeta setMetaAddress(String metaAddress) {
        this.metaAddress = metaAddress;
        return this;
    }
    public String getMetaAddress() {
        return this.metaAddress;
    }

    public JuiceMeta setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public JuiceMeta setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public JuiceMeta setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

    public JuiceMeta setVswitchId(String vswitchId) {
        this.vswitchId = vswitchId;
        return this;
    }
    public String getVswitchId() {
        return this.vswitchId;
    }

    public JuiceMeta setZoneId(String zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public String getZoneId() {
        return this.zoneId;
    }

}
