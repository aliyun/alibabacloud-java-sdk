// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeContainerGroupedFieldDetailRequest extends TeaModel {
    /**
     * <p>Specifies the conditions for searching assets. This parameter is in JSON format. Separate multiple conditions with commas (,). Example: <code>[{&quot;name&quot;:&quot;riskStatus&quot;,&quot;value&quot;:&quot;YES&quot;},{&quot;name&quot;:&quot;riskLevel&quot;,&quot;value&quot;:&quot;2&quot;}]</code>.</p>
     * <blockquote>
     * <p>You can search for assets by using conditions such as the instance ID, instance name, VPC ID, region, and public IP address. You can call the <a href="~~DescribeCriteria~~">DescribeCriteria</a> operation to query the supported search conditions.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;name&quot;:&quot;clusterId&quot;,&quot;value&quot;:&quot;cfd26658431084c73a48dd97328ba8acf&quot;}]</p>
     */
    @NameInMap("Criteria")
    public String criteria;

    /**
     * <p>The search field. Valid values:</p>
     * <ul>
     * <li><strong>pod</strong>: Pod.</li>
     * <li><strong>appName</strong>: Application name.</li>
     * <li><strong>clusterId</strong>: Cluster ID.</li>
     * <li><strong>namespace</strong>: Namespace.</li>
     * <li><strong>image</strong>: Image.</li>
     * <li><strong>containerScan</strong>: Container scan.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pod</p>
     */
    @NameInMap("GroupField")
    public String groupField;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DescribeContainerGroupedFieldDetailRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeContainerGroupedFieldDetailRequest self = new DescribeContainerGroupedFieldDetailRequest();
        return TeaModel.build(map, self);
    }

    public DescribeContainerGroupedFieldDetailRequest setCriteria(String criteria) {
        this.criteria = criteria;
        return this;
    }
    public String getCriteria() {
        return this.criteria;
    }

    public DescribeContainerGroupedFieldDetailRequest setGroupField(String groupField) {
        this.groupField = groupField;
        return this;
    }
    public String getGroupField() {
        return this.groupField;
    }

    public DescribeContainerGroupedFieldDetailRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
