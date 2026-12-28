// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListIntegrationPolicyCollectorJobTargetsShrinkRequest extends TeaModel {
    /**
     * <p>The bound resource ID. This parameter is used when the policy ID is unavailable in container scenarios.</p>
     * 
     * <strong>example:</strong>
     * <p>ca1234b1234567abc1def2a34b56789ab</p>
     */
    @NameInMap("bindResourceId")
    public String bindResourceId;

    /**
     * <p>The name of the collector used in scenarios without a release. You can obtain the collectorName from the response of ListIntegrationPolicyCollectors and pass it together with integrationPolicyId.</p>
     * 
     * <strong>example:</strong>
     * <p>sample-probe</p>
     */
    @NameInMap("collectorName")
    public String collectorName;

    /**
     * <p>The release name of the collector.</p>
     * 
     * <strong>example:</strong>
     * <p>collector:sample-probe:sample:policy-1a2345678b9c01234d5678901ef2a345</p>
     */
    @NameInMap("collectorReleaseName")
    public String collectorReleaseName;

    /**
     * <p>The policy ID.</p>
     * 
     * <strong>example:</strong>
     * <p>policy-1a2345678b9c01234d5678901ef2a345</p>
     */
    @NameInMap("integrationPolicyId")
    public String integrationPolicyId;

    /**
     * <p>The job name. If this parameter is specified, the target list is queried.</p>
     * 
     * <strong>example:</strong>
     * <p>prometheus</p>
     */
    @NameInMap("jobName")
    public String jobName;

    /**
     * <p>The keyword used to filter collection tasks by performing a contains match on the task name.</p>
     * 
     * <strong>example:</strong>
     * <p>prom</p>
     */
    @NameInMap("jobNameFilter")
    public String jobNameFilter;

    /**
     * <p>The service discovery or target labels. This parameter takes effect only when the target list is queried.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;job&quot;:&quot;prometheus&quot;}</p>
     */
    @NameInMap("labels")
    public String labelsShrink;

    /**
     * <p>The maximum number of entries to return on a single page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public String maxResults;

    /**
     * <p>The pagination token.</p>
     * 
     * <strong>example:</strong>
     * <p>pagecursor0000000000000000000000000000000000000000000000000000000000000000000002</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The target state, such as up, down, or unknown. This parameter takes effect only when the target list is queried.</p>
     * 
     * <strong>example:</strong>
     * <p>down</p>
     */
    @NameInMap("state")
    public String state;

    /**
     * <p>The target IP address. This parameter takes effect only when the target list is queried.</p>
     * 
     * <strong>example:</strong>
     * <p>127.0.0.1</p>
     */
    @NameInMap("targetIp")
    public String targetIp;

    public static ListIntegrationPolicyCollectorJobTargetsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListIntegrationPolicyCollectorJobTargetsShrinkRequest self = new ListIntegrationPolicyCollectorJobTargetsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListIntegrationPolicyCollectorJobTargetsShrinkRequest setBindResourceId(String bindResourceId) {
        this.bindResourceId = bindResourceId;
        return this;
    }
    public String getBindResourceId() {
        return this.bindResourceId;
    }

    public ListIntegrationPolicyCollectorJobTargetsShrinkRequest setCollectorName(String collectorName) {
        this.collectorName = collectorName;
        return this;
    }
    public String getCollectorName() {
        return this.collectorName;
    }

    public ListIntegrationPolicyCollectorJobTargetsShrinkRequest setCollectorReleaseName(String collectorReleaseName) {
        this.collectorReleaseName = collectorReleaseName;
        return this;
    }
    public String getCollectorReleaseName() {
        return this.collectorReleaseName;
    }

    public ListIntegrationPolicyCollectorJobTargetsShrinkRequest setIntegrationPolicyId(String integrationPolicyId) {
        this.integrationPolicyId = integrationPolicyId;
        return this;
    }
    public String getIntegrationPolicyId() {
        return this.integrationPolicyId;
    }

    public ListIntegrationPolicyCollectorJobTargetsShrinkRequest setJobName(String jobName) {
        this.jobName = jobName;
        return this;
    }
    public String getJobName() {
        return this.jobName;
    }

    public ListIntegrationPolicyCollectorJobTargetsShrinkRequest setJobNameFilter(String jobNameFilter) {
        this.jobNameFilter = jobNameFilter;
        return this;
    }
    public String getJobNameFilter() {
        return this.jobNameFilter;
    }

    public ListIntegrationPolicyCollectorJobTargetsShrinkRequest setLabelsShrink(String labelsShrink) {
        this.labelsShrink = labelsShrink;
        return this;
    }
    public String getLabelsShrink() {
        return this.labelsShrink;
    }

    public ListIntegrationPolicyCollectorJobTargetsShrinkRequest setMaxResults(String maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public String getMaxResults() {
        return this.maxResults;
    }

    public ListIntegrationPolicyCollectorJobTargetsShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListIntegrationPolicyCollectorJobTargetsShrinkRequest setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

    public ListIntegrationPolicyCollectorJobTargetsShrinkRequest setTargetIp(String targetIp) {
        this.targetIp = targetIp;
        return this;
    }
    public String getTargetIp() {
        return this.targetIp;
    }

}
