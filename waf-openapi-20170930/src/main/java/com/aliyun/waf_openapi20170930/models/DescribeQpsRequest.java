// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class DescribeQpsRequest extends TeaModel {
    @NameInMap("Domain")
    public String domain;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("EndMillisecond")
    public Long endMillisecond;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("Field")
    public java.util.List<String> field;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("Interval")
    public Integer interval;

    @NameInMap("Region")
    public String region;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("StartMillisecond")
    public Long startMillisecond;

    public static DescribeQpsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeQpsRequest self = new DescribeQpsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeQpsRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public DescribeQpsRequest setEndMillisecond(Long endMillisecond) {
        this.endMillisecond = endMillisecond;
        return this;
    }
    public Long getEndMillisecond() {
        return this.endMillisecond;
    }

    public DescribeQpsRequest setField(java.util.List<String> field) {
        this.field = field;
        return this;
    }
    public java.util.List<String> getField() {
        return this.field;
    }

    public DescribeQpsRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeQpsRequest setInterval(Integer interval) {
        this.interval = interval;
        return this;
    }
    public Integer getInterval() {
        return this.interval;
    }

    public DescribeQpsRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public DescribeQpsRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public DescribeQpsRequest setStartMillisecond(Long startMillisecond) {
        this.startMillisecond = startMillisecond;
        return this;
    }
    public Long getStartMillisecond() {
        return this.startMillisecond;
    }

}
