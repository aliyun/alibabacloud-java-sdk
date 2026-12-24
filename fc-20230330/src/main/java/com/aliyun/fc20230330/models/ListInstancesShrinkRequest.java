// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class ListInstancesShrinkRequest extends TeaModel {
    /**
     * <p>The end time. The value is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1790899200000</p>
     */
    @NameInMap("endTimeMs")
    public Long endTimeMs;

    /**
     * <p>The list of instance IDs.</p>
     */
    @NameInMap("instanceIds")
    public String instanceIdsShrink;

    /**
     * <p>The list of instance statuses.</p>
     */
    @NameInMap("instanceStatus")
    public String instanceStatusShrink;

    /**
     * <p>The maximum number of instances to return.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("limit")
    public String limit;

    /**
     * <p>The version or alias of the function.</p>
     * 
     * <strong>example:</strong>
     * <p>LATEST</p>
     */
    @NameInMap("qualifier")
    public String qualifier;

    /**
     * <p>The start marker.</p>
     * 
     * <strong>example:</strong>
     * <p>c-01234567-89abcdef-0123456789ab～</p>
     */
    @NameInMap("startKey")
    public String startKey;

    /**
     * <p>The start time. The value is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1790812800000</p>
     */
    @NameInMap("startTimeMs")
    public Long startTimeMs;

    /**
     * <p>Specifies whether to list all instances. Valid values: true, false.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("withAllActive")
    public Boolean withAllActive;

    public static ListInstancesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListInstancesShrinkRequest self = new ListInstancesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListInstancesShrinkRequest setEndTimeMs(Long endTimeMs) {
        this.endTimeMs = endTimeMs;
        return this;
    }
    public Long getEndTimeMs() {
        return this.endTimeMs;
    }

    public ListInstancesShrinkRequest setInstanceIdsShrink(String instanceIdsShrink) {
        this.instanceIdsShrink = instanceIdsShrink;
        return this;
    }
    public String getInstanceIdsShrink() {
        return this.instanceIdsShrink;
    }

    public ListInstancesShrinkRequest setInstanceStatusShrink(String instanceStatusShrink) {
        this.instanceStatusShrink = instanceStatusShrink;
        return this;
    }
    public String getInstanceStatusShrink() {
        return this.instanceStatusShrink;
    }

    public ListInstancesShrinkRequest setLimit(String limit) {
        this.limit = limit;
        return this;
    }
    public String getLimit() {
        return this.limit;
    }

    public ListInstancesShrinkRequest setQualifier(String qualifier) {
        this.qualifier = qualifier;
        return this;
    }
    public String getQualifier() {
        return this.qualifier;
    }

    public ListInstancesShrinkRequest setStartKey(String startKey) {
        this.startKey = startKey;
        return this;
    }
    public String getStartKey() {
        return this.startKey;
    }

    public ListInstancesShrinkRequest setStartTimeMs(Long startTimeMs) {
        this.startTimeMs = startTimeMs;
        return this;
    }
    public Long getStartTimeMs() {
        return this.startTimeMs;
    }

    public ListInstancesShrinkRequest setWithAllActive(Boolean withAllActive) {
        this.withAllActive = withAllActive;
        return this;
    }
    public Boolean getWithAllActive() {
        return this.withAllActive;
    }

}
