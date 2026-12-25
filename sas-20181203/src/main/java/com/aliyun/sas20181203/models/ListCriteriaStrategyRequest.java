// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListCriteriaStrategyRequest extends TeaModel {
    /**
     * <p>The cluster ID.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeGroupedContainerInstances~~">DescribeGroupedContainerInstances</a> operation to query this value.</p>
     * </blockquote>
     * <p>You must specify at least one of the following parameters: ClusterId, StrategyName, Namespace, ImageName, and Label. If none of these parameters are specified, the service returns HTTP 400 with the error code -101 and the error message &quot;Param Not Null or Empty&quot;.</p>
     * 
     * <strong>example:</strong>
     * <p>c4af4fdf38a98496a9b63c2be5dae****</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The name of the image.</p>
     * <blockquote>
     * <p>You can call the <a href="~~GetOpaClusterImageList~~">GetOpaClusterImageList</a> operation to query this value.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>testImage</p>
     */
    @NameInMap("ImageName")
    public String imageName;

    /**
     * <p>The container label.</p>
     * <blockquote>
     * <p>You can call the <a href="~~GetOpaClusterLabelList~~">GetOpaClusterLabelList</a> operation to query this value.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>testlabel</p>
     */
    @NameInMap("Label")
    public String label;

    /**
     * <p>The namespace of the cluster.</p>
     * <blockquote>
     * <p>You can call the <a href="~~GetOpaClusterNamespaceList~~">GetOpaClusterNamespaceList</a> operation to query this value.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Namespace")
    public String namespace;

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
     * <p>The name of the container proactive defense rule.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("StrategyName")
    public String strategyName;

    public static ListCriteriaStrategyRequest build(java.util.Map<String, ?> map) throws Exception {
        ListCriteriaStrategyRequest self = new ListCriteriaStrategyRequest();
        return TeaModel.build(map, self);
    }

    public ListCriteriaStrategyRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public ListCriteriaStrategyRequest setImageName(String imageName) {
        this.imageName = imageName;
        return this;
    }
    public String getImageName() {
        return this.imageName;
    }

    public ListCriteriaStrategyRequest setLabel(String label) {
        this.label = label;
        return this;
    }
    public String getLabel() {
        return this.label;
    }

    public ListCriteriaStrategyRequest setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public ListCriteriaStrategyRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ListCriteriaStrategyRequest setStrategyName(String strategyName) {
        this.strategyName = strategyName;
        return this;
    }
    public String getStrategyName() {
        return this.strategyName;
    }

}
