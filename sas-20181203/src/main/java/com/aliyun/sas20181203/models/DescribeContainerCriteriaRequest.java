// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeContainerCriteriaRequest extends TeaModel {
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
     * 
     * <strong>example:</strong>
     * <p>clusterId</p>
     */
    @NameInMap("GroupField")
    public String groupField;

    /**
     * <p>Specifies whether to include connected multi-cloud clusters in the cluster search criteria. If this parameter is set to true, GroupField must be set to clusterId. If this parameter is not specified or is set to false, the original search criteria are used.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IncludeMulticloud")
    public Boolean includeMulticloud;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The value of the search field. Fuzzy search is supported for application names, node names, namespaces, cluster names, public IP addresses, pod IP addresses, regions, pods, instance IDs, cluster IDs, and container IDs.</p>
     * 
     * <strong>example:</strong>
     * <p>cfb41a869c71e4678a97021582dd8a****</p>
     */
    @NameInMap("Value")
    public String value;

    public static DescribeContainerCriteriaRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeContainerCriteriaRequest self = new DescribeContainerCriteriaRequest();
        return TeaModel.build(map, self);
    }

    public DescribeContainerCriteriaRequest setGroupField(String groupField) {
        this.groupField = groupField;
        return this;
    }
    public String getGroupField() {
        return this.groupField;
    }

    public DescribeContainerCriteriaRequest setIncludeMulticloud(Boolean includeMulticloud) {
        this.includeMulticloud = includeMulticloud;
        return this;
    }
    public Boolean getIncludeMulticloud() {
        return this.includeMulticloud;
    }

    public DescribeContainerCriteriaRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribeContainerCriteriaRequest setValue(String value) {
        this.value = value;
        return this;
    }
    public String getValue() {
        return this.value;
    }

}
