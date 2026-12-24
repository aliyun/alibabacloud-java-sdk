// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListPrometheusClustersShrinkRequest extends TeaModel {
    /**
     * <p>The maximum number of records to return.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The query token.</p>
     * 
     * <strong>example:</strong>
     * <p>00112233445566778899aabbccddeeff00112233445566778899aabbccddeeff00112233445566778899aabbccddeeff</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The name of the instance. Partial matching is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>name1</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("prometheusClusterName")
    public String prometheusClusterName;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-aek2ynnt6yncany</p>
     */
    @NameInMap("resourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The list of tags.</p>
     */
    @NameInMap("tag")
    public String tagShrink;

    public static ListPrometheusClustersShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListPrometheusClustersShrinkRequest self = new ListPrometheusClustersShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListPrometheusClustersShrinkRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListPrometheusClustersShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListPrometheusClustersShrinkRequest setPrometheusClusterName(String prometheusClusterName) {
        this.prometheusClusterName = prometheusClusterName;
        return this;
    }
    public String getPrometheusClusterName() {
        return this.prometheusClusterName;
    }

    public ListPrometheusClustersShrinkRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public ListPrometheusClustersShrinkRequest setTagShrink(String tagShrink) {
        this.tagShrink = tagShrink;
        return this;
    }
    public String getTagShrink() {
        return this.tagShrink;
    }

}
