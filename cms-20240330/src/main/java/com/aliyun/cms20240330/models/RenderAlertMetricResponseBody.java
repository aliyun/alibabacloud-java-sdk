// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class RenderAlertMetricResponseBody extends TeaModel {
    /**
     * <p>The input metric ID used to confirm the request source.</p>
     * 
     * <strong>example:</strong>
     * <p>metric-group-123</p>
     */
    @NameInMap("alertMetricId")
    public String alertMetricId;

    /**
     * <p>The rendered complete query expression that can be directly executed.</p>
     * 
     * <strong>example:</strong>
     * <p>avg(container_cpu_usage_seconds_total{instance=&quot;i-abc123&quot;, region=&quot;cn-hangzhou&quot;}) by (pod)</p>
     */
    @NameInMap("expr")
    public String expr;

    /**
     * <p>The unique ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>0CEC5375-C554-562B-A65F-*****</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static RenderAlertMetricResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RenderAlertMetricResponseBody self = new RenderAlertMetricResponseBody();
        return TeaModel.build(map, self);
    }

    public RenderAlertMetricResponseBody setAlertMetricId(String alertMetricId) {
        this.alertMetricId = alertMetricId;
        return this;
    }
    public String getAlertMetricId() {
        return this.alertMetricId;
    }

    public RenderAlertMetricResponseBody setExpr(String expr) {
        this.expr = expr;
        return this;
    }
    public String getExpr() {
        return this.expr;
    }

    public RenderAlertMetricResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
