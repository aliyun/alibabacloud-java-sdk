// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeAssetsSecurityEventSummaryRequest extends TeaModel {
    /**
     * <p>The ID of the container cluster to query.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeGroupedContainerInstances~~">DescribeGroupedContainerInstances</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cc58f827d893f4d7fb3e34b5d4395****</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The container search field. Valid values:</p>
     * <ul>
     * <li><strong>instanceId</strong>: the container instance ID</li>
     * <li><strong>clusterId</strong>: the cluster ID</li>
     * <li><strong>regionId</strong>: the container region</li>
     * <li><strong>clusterName</strong>: the cluster name</li>
     * <li><strong>image</strong>: the image name</li>
     * <li><strong>imageRepoName</strong>: the image repository name</li>
     * <li><strong>imageRepoNamespace</strong>: the image repository namespace</li>
     * <li><strong>imageRepoTag</strong>: the image repository tag</li>
     * <li><strong>imageDigest</strong>: the image digest</li>
     * <li><strong>clusterType</strong>: the cluster type</li>
     * <li><strong>hostIp</strong>: the public IP address</li>
     * <li><strong>pod</strong>: the pod</li>
     * <li><strong>podIp</strong>: the pod IP address</li>
     * <li><strong>containerId</strong>: the container ID</li>
     * <li><strong>vulStatus</strong>: whether the container has vulnerabilities</li>
     * <li><strong>alarmStatus</strong>: whether the container has security alerts</li>
     * <li><strong>riskStatus</strong>: whether the container has risks</li>
     * <li><strong>riskLevel</strong>: the risk level of the container</li>
     * <li><strong>containerScope</strong>: the container type</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>clusterName</p>
     */
    @NameInMap("ContainerFieldName")
    public String containerFieldName;

    /**
     * <p>The value of the container search field.</p>
     * 
     * <strong>example:</strong>
     * <p>arms-prom-operator</p>
     */
    @NameInMap("ContainerFieldValue")
    public String containerFieldValue;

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

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The source IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>113.108.XX.XX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    public static DescribeAssetsSecurityEventSummaryRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeAssetsSecurityEventSummaryRequest self = new DescribeAssetsSecurityEventSummaryRequest();
        return TeaModel.build(map, self);
    }

    public DescribeAssetsSecurityEventSummaryRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public DescribeAssetsSecurityEventSummaryRequest setContainerFieldName(String containerFieldName) {
        this.containerFieldName = containerFieldName;
        return this;
    }
    public String getContainerFieldName() {
        return this.containerFieldName;
    }

    public DescribeAssetsSecurityEventSummaryRequest setContainerFieldValue(String containerFieldValue) {
        this.containerFieldValue = containerFieldValue;
        return this;
    }
    public String getContainerFieldValue() {
        return this.containerFieldValue;
    }

    public DescribeAssetsSecurityEventSummaryRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribeAssetsSecurityEventSummaryRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public DescribeAssetsSecurityEventSummaryRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

}
