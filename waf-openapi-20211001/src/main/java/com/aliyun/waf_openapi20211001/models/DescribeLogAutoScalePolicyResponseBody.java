// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20211001.models;

import com.aliyun.tea.*;

public class DescribeLogAutoScalePolicyResponseBody extends TeaModel {
    /**
     * <p>Indicates whether automatic capacity expansion for logs is enabled. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: enabled.</p>
     * </li>
     * <li><p><strong>false</strong>: disabled.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ExpandEnabled")
    public Boolean expandEnabled;

    /**
     * <p>The maximum capacity for automatic log expansion. Unit: TB.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("ExpandMaxCapacityTB")
    public Double expandMaxCapacityTB;

    /**
     * <p>The log capacity increment for each expansion. Unit: TB.</p>
     * 
     * <strong>example:</strong>
     * <p>0.1</p>
     */
    @NameInMap("ExpandStepTB")
    public Double expandStepTB;

    /**
     * <p>The log usage threshold that triggers capacity expansion. Unit: percentage.</p>
     * 
     * <strong>example:</strong>
     * <p>95</p>
     */
    @NameInMap("ExpandThresholdPercent")
    public Integer expandThresholdPercent;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>0C4ADFD4-5B7D-591D-A607-A45C*****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeLogAutoScalePolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeLogAutoScalePolicyResponseBody self = new DescribeLogAutoScalePolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeLogAutoScalePolicyResponseBody setExpandEnabled(Boolean expandEnabled) {
        this.expandEnabled = expandEnabled;
        return this;
    }
    public Boolean getExpandEnabled() {
        return this.expandEnabled;
    }

    public DescribeLogAutoScalePolicyResponseBody setExpandMaxCapacityTB(Double expandMaxCapacityTB) {
        this.expandMaxCapacityTB = expandMaxCapacityTB;
        return this;
    }
    public Double getExpandMaxCapacityTB() {
        return this.expandMaxCapacityTB;
    }

    public DescribeLogAutoScalePolicyResponseBody setExpandStepTB(Double expandStepTB) {
        this.expandStepTB = expandStepTB;
        return this;
    }
    public Double getExpandStepTB() {
        return this.expandStepTB;
    }

    public DescribeLogAutoScalePolicyResponseBody setExpandThresholdPercent(Integer expandThresholdPercent) {
        this.expandThresholdPercent = expandThresholdPercent;
        return this;
    }
    public Integer getExpandThresholdPercent() {
        return this.expandThresholdPercent;
    }

    public DescribeLogAutoScalePolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
