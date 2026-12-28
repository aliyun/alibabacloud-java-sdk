// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GenerateClusterScannerWebhookYamlRequest extends TeaModel {
    /**
     * <p>The ID of the container cluster.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeGroupedContainerInstances~~">DescribeGroupedContainerInstances</a> operation to obtain this parameter from the ClusterId field.
     * Note: This parameter only supports the ClusterId of container service ACK clusters. Self-managed Kubernetes clusters or clusters registered by using the GenerateK8sAccessInfo operation are not supported by this operation. You can invoke the DescribeContainerServiceK8sClusters operation to query active ACK clusters.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>c3aaf6c8085f84791882eef200cd2****</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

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

    /**
     * <p>Specifies whether the incremental scan switch is enabled. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Disabled.</li>
     * <li><strong>1</strong>: Enabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("WebhookOpen")
    public Integer webhookOpen;

    public static GenerateClusterScannerWebhookYamlRequest build(java.util.Map<String, ?> map) throws Exception {
        GenerateClusterScannerWebhookYamlRequest self = new GenerateClusterScannerWebhookYamlRequest();
        return TeaModel.build(map, self);
    }

    public GenerateClusterScannerWebhookYamlRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public GenerateClusterScannerWebhookYamlRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public GenerateClusterScannerWebhookYamlRequest setWebhookOpen(Integer webhookOpen) {
        this.webhookOpen = webhookOpen;
        return this;
    }
    public Integer getWebhookOpen() {
        return this.webhookOpen;
    }

}
