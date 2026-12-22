// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class ListNodesRequest extends TeaModel {
    /**
     * <p>The cluster ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>c-b933c5aac8fe****</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The maximum number of entries to return per request. Valid values: 1 to 100.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token that specifies the starting position for the query. Leave this parameter empty to start the query from the beginning.</p>
     * 
     * <strong>example:</strong>
     * <p>DD6B1B2A-5837-5237-ABE4-FF0C89568980</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The IDs of the node groups.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;ng-869471354ecd****&quot;]</p>
     */
    @NameInMap("NodeGroupIds")
    public java.util.List<String> nodeGroupIds;

    /**
     * <p>The IDs of the nodes.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;i-bp1cudc25w2bfwl5****&quot;]</p>
     */
    @NameInMap("NodeIds")
    public java.util.List<String> nodeIds;

    /**
     * <p>The names of the nodes.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;core1-1&quot;]</p>
     */
    @NameInMap("NodeNames")
    public java.util.List<String> nodeNames;

    /**
     * <p>The states of the nodes.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;CREATED&quot;]</p>
     */
    @NameInMap("NodeStates")
    public java.util.List<String> nodeStates;

    /**
     * <p>The private IP addresses.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;172.12.0.91&quot;]</p>
     */
    @NameInMap("PrivateIps")
    public java.util.List<String> privateIps;

    /**
     * <p>The public IP addresses.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;120.13.14.38&quot;]</p>
     */
    @NameInMap("PublicIps")
    public java.util.List<String> publicIps;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The tags bound to the nodes.</p>
     */
    @NameInMap("Tags")
    public java.util.List<Tag> tags;

    public static ListNodesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListNodesRequest self = new ListNodesRequest();
        return TeaModel.build(map, self);
    }

    public ListNodesRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public ListNodesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListNodesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListNodesRequest setNodeGroupIds(java.util.List<String> nodeGroupIds) {
        this.nodeGroupIds = nodeGroupIds;
        return this;
    }
    public java.util.List<String> getNodeGroupIds() {
        return this.nodeGroupIds;
    }

    public ListNodesRequest setNodeIds(java.util.List<String> nodeIds) {
        this.nodeIds = nodeIds;
        return this;
    }
    public java.util.List<String> getNodeIds() {
        return this.nodeIds;
    }

    public ListNodesRequest setNodeNames(java.util.List<String> nodeNames) {
        this.nodeNames = nodeNames;
        return this;
    }
    public java.util.List<String> getNodeNames() {
        return this.nodeNames;
    }

    public ListNodesRequest setNodeStates(java.util.List<String> nodeStates) {
        this.nodeStates = nodeStates;
        return this;
    }
    public java.util.List<String> getNodeStates() {
        return this.nodeStates;
    }

    public ListNodesRequest setPrivateIps(java.util.List<String> privateIps) {
        this.privateIps = privateIps;
        return this;
    }
    public java.util.List<String> getPrivateIps() {
        return this.privateIps;
    }

    public ListNodesRequest setPublicIps(java.util.List<String> publicIps) {
        this.publicIps = publicIps;
        return this;
    }
    public java.util.List<String> getPublicIps() {
        return this.publicIps;
    }

    public ListNodesRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ListNodesRequest setTags(java.util.List<Tag> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.List<Tag> getTags() {
        return this.tags;
    }

}
