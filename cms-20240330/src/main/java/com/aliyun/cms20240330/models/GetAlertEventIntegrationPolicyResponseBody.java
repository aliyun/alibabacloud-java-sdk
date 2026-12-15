// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetAlertEventIntegrationPolicyResponseBody extends TeaModel {
    /**
     * <p>The integration object.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;alertEventIntegrationPolicyId&quot;: &quot;123123123123123123123&quot;,
     *     &quot;alertEventIntegrationPolicyName&quot;: &quot;My History&quot;,
     *     &quot;createTime&quot;: 1749451889000,
     *     &quot;defaultIntegrationRule&quot;: false,
     *     &quot;description&quot;: &quot;This is a note&quot;,
     *     &quot;enabled&quot;: true,
     *     &quot;token&quot;: &quot;10-123123123123&quot;,
     *     &quot;transformerSetting&quot;: [
     *       {
     *         &quot;source&quot;: &quot;data.subject&quot;,
     *         &quot;target&quot;: &quot;SUBJECT&quot;,
     *         &quot;type&quot;: &quot;SET_FIELD&quot;
     *       },
     *       {
     *         &quot;source&quot;: &quot;data.severity&quot;,
     *         &quot;target&quot;: &quot;SEVERITY&quot;,
     *         &quot;type&quot;: &quot;SET_FIELD&quot;
     *       },
     *       {
     *         &quot;source&quot;: &quot;data.startAlarmTime&quot;,
     *         &quot;target&quot;: &quot;TIME&quot;,
     *         &quot;type&quot;: &quot;SET_FIELD&quot;
     *       },
     *       {
     *         &quot;source&quot;: &quot;data.source&quot;,
     *         &quot;target&quot;: &quot;SOURCE&quot;,
     *         &quot;type&quot;: &quot;SET_FIELD&quot;
     *       },
     *       {
     *         &quot;source&quot;: &quot;data.status&quot;,
     *         &quot;target&quot;: &quot;STATUS&quot;,
     *         &quot;type&quot;: &quot;SET_FIELD&quot;
     *       },
     *       {
     *         &quot;labelKey&quot;: &quot;mylables&quot;,
     *         &quot;target&quot;: &quot;LABELS&quot;,
     *         &quot;type&quot;: &quot;SET_FIELD&quot;,
     *         &quot;value&quot;: &quot;mytest001&quot;
     *       },
     *       {
     *         &quot;labelKey&quot;: &quot;tags&quot;,
     *         &quot;source&quot;: &quot;data.resource.tags&quot;,
     *         &quot;target&quot;: &quot;RESOURCE_TAGS&quot;,
     *         &quot;type&quot;: &quot;SET_FIELD&quot;
     *       }
     *     ],
     *     &quot;type&quot;: &quot;ALERT_CUSTOM&quot;,
     *     &quot;updateTime&quot;: 1749611870000
     *   }</p>
     */
    @NameInMap("alertEventIntegrationPolicy")
    public AlertEventIntegrationPolicyForView alertEventIntegrationPolicy;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>0B9377D9-C56B-5C2E-A8A4-A01D6CC3F4B8</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetAlertEventIntegrationPolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAlertEventIntegrationPolicyResponseBody self = new GetAlertEventIntegrationPolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAlertEventIntegrationPolicyResponseBody setAlertEventIntegrationPolicy(AlertEventIntegrationPolicyForView alertEventIntegrationPolicy) {
        this.alertEventIntegrationPolicy = alertEventIntegrationPolicy;
        return this;
    }
    public AlertEventIntegrationPolicyForView getAlertEventIntegrationPolicy() {
        return this.alertEventIntegrationPolicy;
    }

    public GetAlertEventIntegrationPolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
